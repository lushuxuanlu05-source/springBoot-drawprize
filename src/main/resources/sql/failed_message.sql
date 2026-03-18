-- 异常消息表：用于持久化死信队列中的异常消息，避免死信队列与普通队列之间的循环
CREATE TABLE IF NOT EXISTS `failed_message` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `message_id` VARCHAR(64) NOT NULL COMMENT '消息id',
    `message_data` TEXT NOT NULL COMMENT '消息内容（JSON）',
    `error_message` VARCHAR(512) DEFAULT NULL COMMENT '异常原因',
    `status` VARCHAR(16) NOT NULL DEFAULT 'PENDING' COMMENT '消息状态：PENDING-待处理, PROCESSED-已处理, FAILED-处理失败',
    `retry_count` INT NOT NULL DEFAULT 0 COMMENT '已重试次数',
    `max_retry_count` INT NOT NULL DEFAULT 3 COMMENT '最大重试次数',
    `gmt_create` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `gmt_modified` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    PRIMARY KEY (`id`),
    UNIQUE INDEX `idx_message_id` (`message_id`),
    INDEX `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='异常消息表';
