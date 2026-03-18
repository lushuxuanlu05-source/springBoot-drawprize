package com.example.lottery_system.common.pojo;

import com.example.lottery_system.common.errorcode.ErrorCode;
import com.example.lottery_system.common.errorcode.GlobalErrorCodeConstants;
import lombok.Data;
import org.springframework.util.Assert;

import java.io.Serializable;
@Data
public class CommonResult<T> implements Serializable {
    private Integer code;
    //正常返回的数据
    private T data;
    //错误码描述
    private String message;

    public static <T> CommonResult<T> success(T data){
        CommonResult<T> result = new CommonResult<>();
        result.code = GlobalErrorCodeConstants.SUCCESS.getCode();
        result.data = data;
        result.message = "处理成功";
        return result;

    }
    public static <T> CommonResult<T> error(Integer code,String message){
        //如果!GlobalErrorCodeConstants.SUCCESS.getCode().equals(code)为true，代码往下走，
        // 如果不为true则直接报一个错误，并打印message的信息
        Assert.isTrue(!GlobalErrorCodeConstants.SUCCESS.getCode().equals(code),
                "code 不是错误的异常");
        CommonResult<T> result = new CommonResult<>();
        result.code = code;
        result.message = message;
        return result;

    }
    public static <T> CommonResult<T> errorCode(ErrorCode errorCode){
        return error(errorCode.getCode(),errorCode.getMsg());
    }


}
