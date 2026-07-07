package com.seckill.controller;

import com.seckill.service.UserService;
import com.seckill.util.Result;
import com.seckill.vo.req.LoginReqVO;
import com.seckill.vo.resp.UserRespVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result<UserRespVO> login(@Valid @RequestBody LoginReqVO reqVO) {
        UserRespVO user = userService.login(reqVO);
        return Result.success(user);
    }
}
