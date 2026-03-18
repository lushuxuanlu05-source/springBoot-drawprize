package com.example.lottery_system.service.impl;

import com.example.lottery_system.common.errorcode.ServiceErrorCodeConstants;
import com.example.lottery_system.common.exception.ServiceException;
import com.example.lottery_system.common.utils.CaptchaUtil;
import com.example.lottery_system.common.utils.RedisUtil;
import com.example.lottery_system.common.utils.RegexUtil;
import com.example.lottery_system.common.utils.SMSUtil;
import com.example.lottery_system.service.VerificationCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VerificationCodeServiceImpl implements VerificationCodeService {

    @Autowired
    private SMSUtil smsUtil;
    @Autowired
    private RedisUtil redisUtil;

    public static final String CAPTCHA_CODE_TIME = "1";
    //因为手机号会在不同的场景中用到，所以存入的时候不能只规定存入phone，要加入前缀来进行区分。
    public static final String VERIFICATION_CODE_PREFIX = "VERIFICATION_CODE_";
    public static final Long VERIFICATION_CODE_TIMEOUT = 60L;
    @Override
    public void sendVerificationCode(String phoneNumber) {
        //校验手机号
        if (!RegexUtil.checkMobile(phoneNumber)) {
            throw new ServiceException(ServiceErrorCodeConstants.PHONE_NUMBER_ERROR);
        }
        //生成验证码
        String code = CaptchaUtil.getCaptcha(6);
        //发送验证码
        smsUtil.sendVerifyCode(phoneNumber,code,CAPTCHA_CODE_TIME);
        //写入redis缓存
        redisUtil.set(VERIFICATION_CODE_PREFIX + phoneNumber,code,VERIFICATION_CODE_TIMEOUT);

    }

    @Override
    public String getVerificationCode(String phoneNumber) {
        //校验手机号
        if (!RegexUtil.checkMobile(phoneNumber)) {
            throw new ServiceException(ServiceErrorCodeConstants.PHONE_NUMBER_ERROR);
        }
        return redisUtil.get(VERIFICATION_CODE_PREFIX + phoneNumber);
    }
}
