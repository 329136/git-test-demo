package com.seckill.service;

import com.seckill.vo.req.SeckillReqVO;
import com.seckill.vo.resp.SeckillResultRespVO;

public interface SeckillService {

    SeckillResultRespVO seckill(SeckillReqVO reqVO);
}
