package com.seckill.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seckill.entity.Goods;
import com.seckill.mapper.GoodsMapper;
import com.seckill.service.GoodsService;
import com.seckill.vo.resp.GoodsRespVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GoodsServiceImpl implements GoodsService {

    @Resource
    private GoodsMapper goodsMapper;

    @Override
    public List<GoodsRespVO> list() {
        List<Goods> goodsList = goodsMapper.selectList(new LambdaQueryWrapper<>());
        return goodsList.stream().map(goods -> {
            GoodsRespVO respVO = new GoodsRespVO();
            BeanUtils.copyProperties(goods, respVO);
            return respVO;
        }).collect(Collectors.toList());
    }

    @Override
    public GoodsRespVO getById(Long id) {
        Goods goods = goodsMapper.selectById(id);
        if (goods == null) {
            return null;
        }
        GoodsRespVO respVO = new GoodsRespVO();
        BeanUtils.copyProperties(goods, respVO);
        return respVO;
    }
}
