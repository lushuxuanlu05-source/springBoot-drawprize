package com.example.lottery_system;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.digest.DigestUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.security.SecureRandom;

@SpringBootTest
public class EncryptTest {
    @Test
    void sha256(){
        //哈希加密
        String encryptHash = DigestUtil.sha256Hex("123456789");
        System.out.println(encryptHash);
//        15e2b0d3c33891ebb0f1ef609ec419420c20e320ce94c65fbc8c3312448eb225
        SecureRandom secureRandom = new SecureRandom();
        byte[] saltBytes = new byte[16];
        secureRandom.nextBytes(saltBytes);
        HexUtil.encodeHexStr(saltBytes);

    }

}
