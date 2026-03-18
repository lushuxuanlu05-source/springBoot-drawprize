package com.example.lottery_system.service.mq;

import com.example.lottery_system.dao.dataobject.FailedMessageDO;
import com.example.lottery_system.dao.mapper.FailedMessageMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

import static com.example.lottery_system.common.config.DirectRabbitConfig.*;

@Component
@RabbitListener(queues = DLX_QUEUE_NAME)
public class DlxReceiver {

    private static final Logger logger = LoggerFactory.getLogger(DlxReceiver.class);

    private static final int MAX_RETRY_COUNT = 3;

    @Autowired
    private FailedMessageMapper failedMessageMapper;

    @RabbitHandler
    public void process(Map<String, String> message) {
        // 死信队列的处理方法
        logger.info("开始处理异常消息！");

        // 正确的流程：
        // 1、接收到异常消息，将异常消息存放到数据库表中
        // 2、存放后，当前异常消息消费完成，死信队列消息处理完成，但异常消息被我们持久化存储到表中了
        // 3、解决异常
        // 4、定时任务判断异常消息表中是否存在数据，如果存在，表示有消息未完成，此时处理消息
        // 5、处理消息：将消息发送给普通队列进行处理
        try {
            String messageId = message.get("messageId");
            // 根据messageId查询是否已存在记录，防止每次都新建导致无限重试
            FailedMessageDO existingMessage = failedMessageMapper.selectByMessageId(messageId);
            if (existingMessage != null) {
                // 已存在记录，增加重试次数
                int newRetryCount = existingMessage.getRetryCount() + 1;
                if (newRetryCount >= existingMessage.getMaxRetryCount()) {
                    // 超过最大重试次数，标记为FAILED，不再重试
                    failedMessageMapper.updateStatusAndRetryCount(existingMessage.getId(), "FAILED", newRetryCount);
                    logger.warn("异常消息已达到最大重试次数，标记为FAILED！messageId:{}, retryCount:{}",
                            messageId, newRetryCount);
                } else {
                    // 未超过最大重试次数，重置为PENDING等待下次重试
                    failedMessageMapper.updateStatusAndRetryCount(existingMessage.getId(), "PENDING", newRetryCount);
                    logger.info("异常消息重试次数+1，messageId:{}, retryCount:{}", messageId, newRetryCount);
                }
            } else {
                // 首次进入死信队列，插入新记录
                FailedMessageDO failedMessageDO = new FailedMessageDO();
                failedMessageDO.setMessageId(messageId);
                failedMessageDO.setMessageData(message.get("messageData"));
                failedMessageDO.setErrorMessage("消息消费异常，已转入死信队列");
                failedMessageDO.setStatus("PENDING");
                failedMessageDO.setRetryCount(0);
                failedMessageDO.setMaxRetryCount(MAX_RETRY_COUNT);
                failedMessageMapper.insert(failedMessageDO);
                logger.info("异常消息已持久化到数据库，messageId:{}", messageId);
            }
        } catch (Exception e) {
            logger.error("持久化异常消息失败！messageId:{}", message.get("messageId"), e);
            // 抛出异常，防止消息被自动ACK后丢失，让消息留在死信队列中等待下次消费
            throw e;
        }
    }
}
