package com.example.lottery_system;


import com.example.lottery_system.service.impl.VerificationCodeServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class VerificationCodeServiceTest {

    @Autowired
    private VerificationCodeServiceImpl verificationCodeService;
    @Test
    void testMessage(){

        verificationCodeService.sendVerificationCode("13363027296");


    }

}
