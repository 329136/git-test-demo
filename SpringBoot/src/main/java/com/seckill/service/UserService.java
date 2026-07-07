package com.seckill.service;

import com.seckill.entity.User;
import com.seckill.vo.req.LoginReqVO;
import com.seckill.vo.resp.UserRespVO;

public interface UserService {

    UserRespVO login(LoginReqVO reqVO);

    User getById(Long userId);
}
