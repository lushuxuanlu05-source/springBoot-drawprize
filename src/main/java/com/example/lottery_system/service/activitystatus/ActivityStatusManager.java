package com.example.lottery_system.service.activitystatus;

import com.example.lottery_system.service.dto.ConvertActivityStatusDTO;
import com.example.lottery_system.service.dto.ConvertActivityStatusDTO;

/**
 * @author: yibo
 */
public interface ActivityStatusManager {

    /**
     * 处理活动相关状态转换
     *
     * @param convertActivityStatusDTO
     */
    void handlerEvent(ConvertActivityStatusDTO convertActivityStatusDTO);


    /**
     * 回滚处理活动相关状态
     *
     * @param convertActivityStatusDTO
     */
    void rollbackHandlerEvent(ConvertActivityStatusDTO convertActivityStatusDTO);

}
