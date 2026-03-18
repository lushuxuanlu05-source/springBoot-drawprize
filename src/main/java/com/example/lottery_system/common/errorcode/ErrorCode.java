package com.example.lottery_system.common.errorcode;

import lombok.Data;

@Data
public class ErrorCode {
    private Integer code;
    private String msg;

    public ErrorCode(Integer code,String msg){
        this.code = code;
        this.msg = msg;

    }

}
