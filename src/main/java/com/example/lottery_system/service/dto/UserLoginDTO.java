package com.example.lottery_system.service.dto;

import com.example.lottery_system.service.enums.UserIdentityEnum;
import lombok.Data;

@Data
public class UserLoginDTO {
    /**
     * JWT 令牌
     */
    private String token;

    /**
     * 登录人员身份
     */
    private UserIdentityEnum identity;
}
