package com.seckill.vo.resp;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrderRespVO {

    private Long id;

    private String orderNo;

    private Long userId;

    private Long goodsId;

    private Long seckillGoodsId;

    private BigDecimal goodsPrice;

    private Integer goodsCount;

    private BigDecimal orderAmount;

    private Integer orderStatus;

    private LocalDateTime createTime;
}
