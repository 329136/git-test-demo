package com.seckill.controller;

import com.seckill.service.SeckillService;
import com.seckill.util.Result;
import com.seckill.vo.req.SeckillReqVO;
import com.seckill.vo.resp.SeckillResultRespVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

@RestController
@RequestMapping("/seckill")
public class SeckillController {

    @Resource
    private SeckillService seckillService;

    @PostMapping("/do")
    public Result<SeckillResultRespVO> seckill(@Valid @RequestBody SeckillReqVO reqVO) {
        SeckillResultRespVO result = seckillService.seckill(reqVO);
        return Result.success(result);
    }
}
