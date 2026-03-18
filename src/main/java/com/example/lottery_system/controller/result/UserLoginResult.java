package com.example.lottery_system.controller.result;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserLoginResult implements Serializable {

    private String token;
    private String identity;


}
