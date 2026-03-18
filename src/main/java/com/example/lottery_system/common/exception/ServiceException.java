package com.example.lottery_system.common.exception;

import com.example.lottery_system.common.errorcode.ErrorCode;
import lombok.Data;
import lombok.EqualsAndHashCode;

//@Date是只能使用自己的Equals和hashcode，使用不了父类的RuntimeException的Equals和hashcode
@Data
@EqualsAndHashCode(callSuper = true)
public class ServiceException extends RuntimeException{
    private Integer code;
    private String message;
    public ServiceException(){

    }
    public ServiceException(Integer code,String message){
        this.code = code;
        this.message = message;
    }
    public ServiceException(ErrorCode errorCode){
        this.code = errorCode.getCode();
        this.message = errorCode.getMsg();

    }

}
