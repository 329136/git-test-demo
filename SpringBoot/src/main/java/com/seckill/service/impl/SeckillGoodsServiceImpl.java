package com.seckill.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seckill.entity.Goods;
import com.seckill.entity.SeckillGoods;
import com.seckill.mapper.GoodsMapper;
import com.seckill.mapper.SeckillGoodsMapper;
import com.seckill.service.SeckillGoodsService;
import com.seckill.vo.resp.SeckillGoodsRespVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SeckillGoodsServiceImpl implements SeckillGoodsService {

    @Resource
    private SeckillGoodsMapper seckillGoodsMapper;

    @Resource
    private GoodsMapper goodsMapper;

    @Override
    public List<SeckillGoodsRespVO> list() {
        List<SeckillGoods> seckillGoodsList = seckillGoodsMapper.selectList(new LambdaQueryWrapper<>());
        if (seckillGoodsList.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        List<Long> goodsIds = seckillGoodsList.stream()
                .map(SeckillGoods::getGoodsId)
                .collect(Collectors.toList());
        List<Goods> goodsList = goodsMapper.selectBatchIds(goodsIds);
        Map<Long, Goods> goodsMap = goodsList.stream()
                .collect(Collectors.toMap(Goods::getId, g -> g));

        return seckillGoodsList.stream().map(seckillGoods -> {
            SeckillGoodsRespVO respVO = new SeckillGoodsRespVO();
            BeanUtils.copyProperties(seckillGoods, respVO);
            Goods goods = goodsMap.get(seckillGoods.getGoodsId());
            if (goods != null) {
                respVO.setGoodsName(goods.getGoodsName());
                respVO.setGoodsTitle(goods.getGoodsTitle());
                respVO.setGoodsImg(goods.getGoodsImg());
                respVO.setGoodsPrice(goods.getGoodsPrice());
            }
            return respVO;
        }).collect(Collectors.toList());
    }

    @Override
    public SeckillGoodsRespVO getById(Long id) {
        SeckillGoods seckillGoods = seckillGoodsMapper.selectById(id);
        if (seckillGoods == null) {
            return null;
        }
        SeckillGoodsRespVO respVO = new SeckillGoodsRespVO();
        BeanUtils.copyProperties(seckillGoods, respVO);
        Goods goods = goodsMapper.selectById(seckillGoods.getGoodsId());
        if (goods != null) {
            respVO.setGoodsName(goods.getGoodsName());
            respVO.setGoodsTitle(goods.getGoodsTitle());
            respVO.setGoodsImg(goods.getGoodsImg());
            respVO.setGoodsPrice(goods.getGoodsPrice());
        }
        return respVO;
    }
}
