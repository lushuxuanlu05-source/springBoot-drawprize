package com.example.lottery_system.controller.param;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRegisterParam {
    @NotBlank(message = "姓名不能为空")
    private String name;
    @NotBlank(message = "邮箱不能为空")
    private String mail;
    @NotBlank(message = "电话不能为空")
    private String phone;

    private String password;
    @NotBlank(message = "身份不能为空")
    private String identity;

}
