package com.example.lottery_system.dao.dataobject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 异常消息持久化对象
 * 用于存储死信队列中的异常消息，避免死信队列与普通队列之间的循环
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class FailedMessageDO extends BaseDO {

    /**
     * 消息id
     */
    private String messageId;

    /**
     * 消息内容（JSON）
     */
    private String messageData;

    /**
     * 异常原因
     */
    private String errorMessage;

    /**
     * 消息状态：PENDING-待处理, PROCESSED-已处理, FAILED-处理失败
     */
    private String status;

    /**
     * 已重试次数
     */
    private Integer retryCount;

    /**
     * 最大重试次数
     */
    private Integer maxRetryCount;
}
