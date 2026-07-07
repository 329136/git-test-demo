package com.seckill.vo.resp;

import lombok.Data;

@Data
public class SeckillResultRespVO {

    private Integer code;

    private String message;

    private Long orderId;

    private String orderNo;
}
