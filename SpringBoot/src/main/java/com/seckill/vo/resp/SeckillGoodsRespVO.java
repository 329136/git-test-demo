package com.seckill.vo.resp;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SeckillGoodsRespVO {

    private Long id;

    private Long goodsId;

    private String goodsName;

    private String goodsTitle;

    private String goodsImg;

    private BigDecimal seckillPrice;

    private BigDecimal goodsPrice;

    private Integer stockCount;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Integer version;
}
