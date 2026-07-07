package com.seckill.service.impl;

import com.seckill.entity.SeckillGoods;
import com.seckill.mapper.SeckillGoodsMapper;
import com.seckill.service.OrderService;
import com.seckill.service.SeckillService;
import com.seckill.vo.req.SeckillReqVO;
import com.seckill.vo.resp.SeckillResultRespVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;

@Slf4j
@Service
public class SeckillServiceImpl implements SeckillService {

    @Resource
    private SeckillGoodsMapper seckillGoodsMapper;

    @Resource
    private OrderService orderService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SeckillResultRespVO seckill(SeckillReqVO reqVO) {
        Long seckillGoodsId = reqVO.getSeckillGoodsId();
        Long userId = reqVO.getUserId();

        SeckillGoods seckillGoods = seckillGoodsMapper.selectById(seckillGoodsId);
        if (seckillGoods == null) {
            return buildError("秒杀商品不存在");
        }

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(seckillGoods.getStartTime())) {
            return buildError("秒杀尚未开始");
        }
        if (now.isAfter(seckillGoods.getEndTime())) {
            return buildError("秒杀已结束");
        }

        if (seckillGoods.getStockCount() <= 0) {
            return buildError("库存不足");
        }

        Long orderId = orderService.createOrder(userId, seckillGoodsId);

        SeckillResultRespVO result = new SeckillResultRespVO();
        result.setCode(200);
        result.setMessage("秒杀成功");
        result.setOrderId(orderId);
        return result;
    }

    private SeckillResultRespVO buildError(String message) {
        SeckillResultRespVO result = new SeckillResultRespVO();
        result.setCode(500);
        result.setMessage(message);
        return result;
    }
}
