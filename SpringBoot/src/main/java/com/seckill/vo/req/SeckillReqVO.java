package com.seckill.vo.req;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class SeckillReqVO {

    @NotNull(message = "秒杀商品ID不能为空")
    private Long seckillGoodsId;

    @NotNull(message = "用户ID不能为空")
    private Long userId;
}
