package com.example.lottery_system.service.mq;

import com.example.lottery_system.dao.dataobject.FailedMessageDO;
import com.example.lottery_system.dao.mapper.FailedMessageMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.example.lottery_system.common.config.DirectRabbitConfig.EXCHANGE_NAME;
import static com.example.lottery_system.common.config.DirectRabbitConfig.ROUTING;

/**
 * 定时任务：检查异常消息表中是否存在待处理的消息，如果存在，重新发送到普通队列进行处理
 */
@Component
public class FailedMessageRetryTask {

    private static final Logger logger = LoggerFactory.getLogger(FailedMessageRetryTask.class);

    @Autowired
    private FailedMessageMapper failedMessageMapper;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    /**
     * 每隔10分钟检查一次异常消息表，将待处理的消息重新发送到普通队列
     */
    @Scheduled(fixedDelay = 10 * 60 * 1000)
    public void retryFailedMessages() {
        List<FailedMessageDO> pendingMessages = failedMessageMapper.selectPendingMessages();
        if (CollectionUtils.isEmpty(pendingMessages)) {
            return;
        }
        logger.info("发现 {} 条待处理的异常消息，开始重试...", pendingMessages.size());
        for (FailedMessageDO failedMessage : pendingMessages) {
            try {
                // 重新构造消息并发送到普通队列
                Map<String, String> message = new HashMap<>();
                message.put("messageId", failedMessage.getMessageId());
                message.put("messageData", failedMessage.getMessageData());
                rabbitTemplate.convertAndSend(EXCHANGE_NAME, ROUTING, message);

                // 发送成功，更新状态为已处理（不增加retryCount，retryCount只在DlxReceiver中失败时增加）
                failedMessageMapper.updateStatusAndRetryCount(
                        failedMessage.getId(),
                        "PROCESSED",
                        failedMessage.getRetryCount());
                logger.info("异常消息重试发送成功，messageId:{}", failedMessage.getMessageId());
            } catch (Exception e) {
                // 发送失败，增加重试次数
                int newRetryCount = failedMessage.getRetryCount() + 1;
                String newStatus = newRetryCount >= failedMessage.getMaxRetryCount() ? "FAILED" : "PENDING";
                failedMessageMapper.updateStatusAndRetryCount(
                        failedMessage.getId(),
                        newStatus,
                        newRetryCount);
                logger.error("异常消息重试发送失败，messageId:{}，已重试次数:{}",
                        failedMessage.getMessageId(), newRetryCount, e);
            }
        }
    }
}
