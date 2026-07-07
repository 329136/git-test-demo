package com.seckill.controller;

import com.seckill.service.GoodsService;
import com.seckill.util.Result;
import com.seckill.vo.resp.GoodsRespVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Resource
    private GoodsService goodsService;

    @GetMapping("/list")
    public Result<List<GoodsRespVO>> list() {
        List<GoodsRespVO> list = goodsService.list();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<GoodsRespVO> getById(@PathVariable Long id) {
        GoodsRespVO goods = goodsService.getById(id);
        return Result.success(goods);
    }
}
