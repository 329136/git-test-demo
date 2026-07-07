package com.seckill.vo.resp;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserRespVO {

    private Long id;

    private String username;

    private String nickname;

    private String phone;

    private String email;

    private Integer status;

    private LocalDateTime createTime;
}
