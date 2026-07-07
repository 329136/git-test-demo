package com.seckill.service;

import com.seckill.vo.resp.SeckillGoodsRespVO;

import java.util.List;

public interface SeckillGoodsService {

    List<SeckillGoodsRespVO> list();

    SeckillGoodsRespVO getById(Long id);
}
