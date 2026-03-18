package com.example.lottery_system;

import com.example.lottery_system.common.utils.SMSUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SendMessageTest {
    @Autowired
    private SMSUtil smsUtil;

    @Test
    void testMessage(){
        smsUtil.sendVerifyCode("17731006153","5201314","2");


    }



}
