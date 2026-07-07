package com.seckill.service.impl;

import com.seckill.service.SeckillService;
import com.seckill.vo.req.SeckillReqVO;
import com.seckill.vo.resp.SeckillResultRespVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class SeckillServiceImpl implements SeckillService {

    @Override
    public SeckillResultRespVO seckill(SeckillReqVO reqVO) {
        SeckillResultRespVO result = new SeckillResultRespVO();
        result.setCode(500);
        result.setMessage("秒杀功能待实现");
        return result;
    }
}
