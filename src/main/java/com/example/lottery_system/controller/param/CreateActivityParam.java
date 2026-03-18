package com.example.lottery_system.controller.param;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class CreateActivityParam {

    @NotBlank(message = "活动名称不能为空！")
    private String activityName;
    /**
     * 描述
     */
    @NotBlank(message = "活动描述不能为空！")
    private String description;
    /**
     * 活动关联奖品列表
     */
    @NotEmpty(message = "活动关联奖品列表不能为空！")
    @Valid //加上这个才可以去校验List里面的参数是不是可以为空，这个notempty只是当前列表不能为空。
    private List<CreatePrizeByActivityParam> activityPrizeList;
    /**
     * 活动关联人员列表
     */
    @NotEmpty(message = "活动关联人员列表不能为空！")
    @Valid
    private List<CreateUserByActivityParam> activityUserList;


}
