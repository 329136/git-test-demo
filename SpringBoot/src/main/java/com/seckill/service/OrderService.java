package com.seckill.service;

import com.seckill.vo.resp.OrderRespVO;

import java.util.List;

public interface OrderService {

    OrderRespVO getById(Long id);

    List<OrderRespVO> listByUserId(Long userId);

    Long createOrder(Long userId, Long seckillGoodsId);
}
