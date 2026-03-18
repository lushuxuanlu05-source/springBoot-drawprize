package com.example.lottery_system.service.dto;

import com.example.lottery_system.service.enums.UserIdentityEnum;
import lombok.Data;

@Data
public class UserDTO {
    /**
     * 用户id
     */
    private Long userId;
    /**
     * 用户名
     */
    private String userName;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 手机号
     */
    private String phoneNumber;
    /**
     * 身份信息
     */
    private UserIdentityEnum identity;

}
