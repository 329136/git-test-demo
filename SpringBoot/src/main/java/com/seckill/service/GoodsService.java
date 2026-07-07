package com.seckill.service;

import com.seckill.vo.resp.GoodsRespVO;

import java.util.List;

public interface GoodsService {

    List<GoodsRespVO> list();

    GoodsRespVO getById(Long id);
}
