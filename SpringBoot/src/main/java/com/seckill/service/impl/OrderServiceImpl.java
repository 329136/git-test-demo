package com.seckill.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seckill.entity.Order;
import com.seckill.entity.SeckillGoods;
import com.seckill.exception.BusinessException;
import com.seckill.mapper.OrderMapper;
import com.seckill.mapper.SeckillGoodsMapper;
import com.seckill.service.OrderService;
import com.seckill.vo.resp.OrderRespVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private SeckillGoodsMapper seckillGoodsMapper;

    @Override
    public OrderRespVO getById(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            return null;
        }
        OrderRespVO respVO = new OrderRespVO();
        BeanUtils.copyProperties(order, respVO);
        return respVO;
    }

    @Override
    public List<OrderRespVO> listByUserId(Long userId) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId)
                .orderByDesc(Order::getCreateTime);
        List<Order> orderList = orderMapper.selectList(wrapper);
        return orderList.stream().map(order -> {
            OrderRespVO respVO = new OrderRespVO();
            BeanUtils.copyProperties(order, respVO);
            return respVO;
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createOrder(Long userId, Long seckillGoodsId) {
        SeckillGoods seckillGoods = seckillGoodsMapper.selectById(seckillGoodsId);
        if (seckillGoods == null) {
            throw new BusinessException("秒杀商品不存在");
        }
        if (seckillGoods.getStockCount() <= 0) {
            throw new BusinessException("库存不足");
        }

        seckillGoods.setStockCount(seckillGoods.getStockCount() - 1);
        seckillGoodsMapper.updateById(seckillGoods);

        Order order = new Order();
        order.setUserId(userId);
        order.setGoodsId(seckillGoods.getGoodsId());
        order.setSeckillGoodsId(seckillGoodsId);
        order.setGoodsPrice(seckillGoods.getSeckillPrice());
        order.setGoodsCount(1);
        order.setOrderAmount(seckillGoods.getSeckillPrice());
        order.setOrderStatus(0);
        order.setOrderNo(generateOrderNo());
        order.setCreateTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.insert(order);

        return order.getId();
    }

    private String generateOrderNo() {
        return "SK" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
