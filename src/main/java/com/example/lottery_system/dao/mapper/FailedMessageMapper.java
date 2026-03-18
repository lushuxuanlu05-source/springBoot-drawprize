package com.example.lottery_system.dao.mapper;

import com.example.lottery_system.dao.dataobject.FailedMessageDO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FailedMessageMapper {

    @Insert("insert into failed_message (message_id, message_data, error_message, status, retry_count, max_retry_count)" +
            " values (#{messageId}, #{messageData}, #{errorMessage}, #{status}, #{retryCount}, #{maxRetryCount})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(FailedMessageDO failedMessageDO);

    @Select("select * from failed_message where status = 'PENDING' and retry_count < max_retry_count")
    List<FailedMessageDO> selectPendingMessages();

    @Update("update failed_message set status = #{status}, retry_count = #{retryCount} where id = #{id}")
    int updateStatusAndRetryCount(@Param("id") Long id, @Param("status") String status, @Param("retryCount") Integer retryCount);

    @Select("select * from failed_message where message_id = #{messageId} limit 1")
    FailedMessageDO selectByMessageId(@Param("messageId") String messageId);
}
