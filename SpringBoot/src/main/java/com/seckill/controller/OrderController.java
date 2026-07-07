package com.seckill.controller;

import com.seckill.service.OrderService;
import com.seckill.util.Result;
import com.seckill.vo.resp.OrderRespVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    private OrderService orderService;

    @GetMapping("/{id}")
    public Result<OrderRespVO> getById(@PathVariable Long id) {
        OrderRespVO order = orderService.getById(id);
        return Result.success(order);
    }

    @GetMapping("/list")
    public Result<List<OrderRespVO>> listByUserId(@RequestParam Long userId) {
        List<OrderRespVO> list = orderService.listByUserId(userId);
        return Result.success(list);
    }
}
