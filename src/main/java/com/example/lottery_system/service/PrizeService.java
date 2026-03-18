package com.example.lottery_system.service;

import com.example.lottery_system.controller.param.CreatePrizeParam;
import com.example.lottery_system.controller.param.PageParam;
import com.example.lottery_system.service.dto.PageListDTO;
import com.example.lottery_system.service.dto.PrizeDTO;
import org.springframework.web.multipart.MultipartFile;

public interface PrizeService {

    Long createPrize(CreatePrizeParam param, MultipartFile picFile);

    PageListDTO<PrizeDTO> findPrizeList(PageParam param);

}
