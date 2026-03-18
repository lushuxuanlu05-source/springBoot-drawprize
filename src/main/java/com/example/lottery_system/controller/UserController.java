package com.example.lottery_system.controller;

import com.example.lottery_system.common.errorcode.ControllerErrorCodeConstants;
import com.example.lottery_system.common.exception.ControllerException;
import com.example.lottery_system.common.pojo.CommonResult;
import com.example.lottery_system.common.utils.JacksonUtil;
import com.example.lottery_system.controller.param.ShortMessageLoginParam;
import com.example.lottery_system.controller.param.UserPasswordLoginParam;
import com.example.lottery_system.controller.param.UserRegisterParam;
import com.example.lottery_system.controller.result.BaseUserInfoResult;
import com.example.lottery_system.controller.result.UserLoginResult;
import com.example.lottery_system.controller.result.UserRegisterResult;
import com.example.lottery_system.service.dto.UserDTO;
import com.example.lottery_system.service.dto.UserLoginDTO;
import com.example.lottery_system.service.dto.UserRegisterDto;
import com.example.lottery_system.service.enums.UserIdentityEnum;
import com.example.lottery_system.service.impl.UserServiceImpl;
import com.example.lottery_system.service.impl.VerificationCodeServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class UserController {
    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private VerificationCodeServiceImpl verificationCodeServicImpl;
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @RequestMapping("/register")
    public CommonResult<UserRegisterResult> register(@Validated @RequestBody UserRegisterParam param){
        //打印接收对象的信息，并转换成json格式日志输出
        logger.info("UserController UserRegisterParam : {}", JacksonUtil.writeValueAsString(param));
        //调用Service层来进行数据处理
        UserRegisterDto userregister = userService.register(param);
        return CommonResult.success(convertToUserRegisterResult(userregister));

    }
    @RequestMapping("/verification-code/send")
    public CommonResult<Boolean> sendVerificationCode(String phoneNumber) {
        logger.info("sendVerificationCode phoneNumber:{}", phoneNumber);
        verificationCodeServicImpl.sendVerificationCode(phoneNumber);
        return CommonResult.success(Boolean.TRUE);
    }
    @RequestMapping("/password/login")
    public CommonResult<UserLoginResult> userPasswordLogin(
            @Validated @RequestBody UserPasswordLoginParam param){
        logger.info("userPasswordLogin UserPasswordLoginParam:{}",
                JacksonUtil.writeValueAsString(param));
        UserLoginDTO userLoginDTO = userService.login(param);
        return CommonResult.success(convertToUserLoginResult(userLoginDTO));

    }
    @RequestMapping("/message/login")
    public CommonResult<UserLoginResult> shortMessageLogin(
            @Validated @RequestBody ShortMessageLoginParam param) {
        logger.info("shortMessageLogin ShortMessageLoginParam:{}",
                JacksonUtil.writeValueAsString(param));
        UserLoginDTO userLoginDTO = userService.login(param);
        return CommonResult.success(convertToUserLoginResult(userLoginDTO));

    }
    @RequestMapping("/base-user/find-list")
    public CommonResult<List<BaseUserInfoResult>> findBaseUserInfo(String identity){
        logger.info("findBaseUserInfo identity:{}", identity);
        List<UserDTO> userDTOList = userService.findUserInfo(
                UserIdentityEnum.forName(identity));
        return CommonResult.success(convertToList(userDTOList));

    }

    public List<BaseUserInfoResult> convertToList(List<UserDTO> userDTOList){
        if (CollectionUtils.isEmpty(userDTOList)) {
            return Arrays.asList();
        }
        return userDTOList.stream()
                .map(userDTO -> {
                    BaseUserInfoResult result = new BaseUserInfoResult();
                    result.setUserId(userDTO.getUserId());
                    result.setUserName(userDTO.getUserName());
                    result.setIdentity(userDTO.getIdentity().name());
                    return result;
                }).collect(Collectors.toList());
    }

    private UserLoginResult convertToUserLoginResult(UserLoginDTO userLoginDTO) {
        if (null == userLoginDTO) {
            throw new ControllerException(ControllerErrorCodeConstants.LOGIN_ERROR);
        }

        UserLoginResult result = new UserLoginResult();
        result.setToken(userLoginDTO.getToken());
        result.setIdentity(userLoginDTO.getIdentity().name());
        return result;

    }

    private UserRegisterResult convertToUserRegisterResult(UserRegisterDto userregister) {
        UserRegisterResult userRegisterResult = new UserRegisterResult();
        if (userregister == null){
            throw new ControllerException(ControllerErrorCodeConstants.REGISTER_ERROR);
        }
        userRegisterResult.setUserId(userregister.getUserId());
        return userRegisterResult;
    }


}
