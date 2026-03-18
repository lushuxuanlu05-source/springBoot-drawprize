package com.example.lottery_system;

import com.example.lottery_system.common.utils.MailUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MailTest {

    @Autowired
    private MailUtil mailUtil;
    @Test
    void sendMessage(){
        mailUtil.sendSampleMail("1418292089@qq.com","上班快乐","嘻嘻老婆，傻老婆");


    }

}
