package com.example.lottery_system.service;

import com.example.lottery_system.controller.param.UserLoginParam;
import com.example.lottery_system.controller.param.UserPasswordLoginParam;
import com.example.lottery_system.controller.param.UserRegisterParam;
import com.example.lottery_system.service.dto.UserDTO;
import com.example.lottery_system.service.dto.UserLoginDTO;
import com.example.lottery_system.service.dto.UserRegisterDto;
import com.example.lottery_system.service.enums.UserIdentityEnum;

import java.util.List;

public interface UserService {

    UserRegisterDto register(UserRegisterParam param);
    UserLoginDTO login(UserLoginParam param);
    List<UserDTO> findUserInfo(UserIdentityEnum forName);

}
