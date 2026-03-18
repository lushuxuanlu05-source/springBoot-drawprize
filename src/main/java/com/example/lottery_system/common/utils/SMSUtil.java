package com.example.lottery_system.common.utils;

import com.aliyun.dypnsapi20170525.Client;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeRequest;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeResponse;
import com.aliyun.tea.TeaException;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.models.RuntimeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SMSUtil {

    private static final Logger logger = LoggerFactory.getLogger(SMSUtil.class);

    //在 application.yml 中配置你的 AK/SK
    @Value("${aliyun.sms.access-key-id}")
    private String accessKeyId;

    @Value("${aliyun.sms.access-key-secret}")
    private String accessKeySecret;

    /**
     * 发送个人版短信验证码
     * @param phoneNumber 手机号
     * @param code        生成的验证码（如 123456）
     */
    public boolean sendVerifyCode(String phoneNumber, String code,String min) {
        try {
            Client client = createClient();

            // 注意：这里用的是 SendSmsVerifyCodeRequest，专门发验证码的请求类
            SendSmsVerifyCodeRequest request = new SendSmsVerifyCodeRequest()
                    .setPhoneNumber(phoneNumber)
                    .setSignName("云渚科技验证平台")   // 填“号码认证服务”里审核的签名
                    .setTemplateCode("100001")     // 填你的模板Code
                    .setTemplateParam("{\"code\":\"" + code + "\",\"min\":\"" + min + "\"}")
                    .setSchemeName("FC220000012415275");  // 方案名称

            RuntimeOptions runtime = new RuntimeOptions();

            // 调用发送短信验证码接口
            SendSmsVerifyCodeResponse response = client.sendSmsVerifyCodeWithOptions(request, runtime);

            // 阿里云 PNS 服务的成功状态码通常也是 "OK"
            if (response.getBody() != null && "OK".equals(response.getBody().getCode())) {
                logger.info("向{}发送验证码成功", phoneNumber);
                return true;
            } else {
                logger.error("向{}发送验证码失败，原因：{}", phoneNumber, response.getBody().getMessage());
                return false;
            }
        } catch (TeaException error) {
            logger.error("阿里云SDK异常，发送失败: {}", error.getMessage());
            return false;
        } catch (Exception _error) {
            logger.error("系统异常，发送失败: {}", _error.getMessage());
            return false;
        }
    }

    /**
     * 初始化 PNS Client
     */
    private Client createClient() throws Exception {
        Config config = new Config()
                .setAccessKeyId(accessKeyId)
                .setAccessKeySecret(accessKeySecret);
        // 注意：号码认证服务的 Endpoint 是 dypnsapi.aliyuncs.com
        config.endpoint = "dypnsapi.aliyuncs.com";
        return new Client(config);
    }
}