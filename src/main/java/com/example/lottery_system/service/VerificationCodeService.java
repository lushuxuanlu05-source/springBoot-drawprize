package com.example.lottery_system.service;

public interface VerificationCodeService {

    void sendVerificationCode(String phoneNumber);

    String getVerificationCode(String phoneNumber);

}
