package com.example.lottery_system.common.exception;

import com.example.lottery_system.common.errorcode.ErrorCode;
import lombok.Data;
import lombok.EqualsAndHashCode;

//@Date是只能使用自己的Equals和hashcode，使用不了父类的RuntimeException的Equals和hashcode
@Data
@EqualsAndHashCode(callSuper = true)
public class ControllerException extends RuntimeException {

    private Integer code;
    private String message;
    //定义无参构造方法是为了序列化
    public ControllerException(){

    }
    public ControllerException(Integer code,String message){
        this.code = code;
        this.message = message;
    }
    public ControllerException(ErrorCode errorCode){
        this.code = errorCode.getCode();
        this.message = errorCode.getMsg();
    }


}
