package com.seckill.controller;

import com.seckill.service.SeckillGoodsService;
import com.seckill.util.Result;
import com.seckill.vo.resp.SeckillGoodsRespVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/seckillGoods")
public class SeckillGoodsController {

    @Resource
    private SeckillGoodsService seckillGoodsService;

    @GetMapping("/list")
    public Result<List<SeckillGoodsRespVO>> list() {
        List<SeckillGoodsRespVO> list = seckillGoodsService.list();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<SeckillGoodsRespVO> getById(@PathVariable Long id) {
        SeckillGoodsRespVO goods = seckillGoodsService.getById(id);
        return Result.success(goods);
    }
}
