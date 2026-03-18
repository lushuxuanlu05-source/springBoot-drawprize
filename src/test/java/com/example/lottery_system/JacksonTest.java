package com.example.lottery_system;

import com.example.lottery_system.common.pojo.CommonResult;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class JacksonTest {
    @Test
    void test() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        //序列化object
        CommonResult<String> result = CommonResult.error(500, "服务器处理异常");
        String str;

        str = objectMapper.writeValueAsString(result);
        System.out.println(str);

        //反序列化
        CommonResult result1 = objectMapper.readValue(str, CommonResult.class);
        System.out.println(result1.getCode() + result1.getMessage());

        //序列化列表
        List<CommonResult<String>> list = Arrays.asList(
                CommonResult.success("success1...."),
                CommonResult.success("success2...")
        );
        String s = objectMapper.writeValueAsString(list);
        System.out.println(s);

        //反序列化列表：
        JavaType javaType = objectMapper.getTypeFactory().constructParametricType(List.class,CommonResult.class);
        list = objectMapper.readValue(s, javaType);
        for (CommonResult<String> commonResult : list) {
            System.out.println(commonResult.getData());
        }

    }


}
