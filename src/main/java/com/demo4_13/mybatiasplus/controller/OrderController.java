package com.demo4_13.mybatiasplus.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.demo4_13.mybatiasplus.pojo.Order;
import com.demo4_13.mybatiasplus.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/add")
    public String addOrder(Order order) {
        boolean success = orderService.save(order);
        return success ? "订单创建成功，订单号：" + order.getOrderNo() : "订单创建失败";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        boolean success = orderService.removeById(id);
        return success ? "订单删除成功" : "订单删除失败";
    }

    @PutMapping("/update")
    public String updateOrder(@RequestParam Long id,
                              @RequestParam(required = false) Integer status) {
        Order order = new Order();
        order.setId(id);
        order.setStatus(status);
        boolean success = orderService.updateById(order);
        return success ? "订单更新成功" : "订单更新失败";
    }

    @GetMapping("/get/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getById(id);
    }

    @GetMapping("/list")
    public List<Order> getAllOrders() {
        return orderService.list();
    }

    @GetMapping("/listByUserId/{userId}")
    public List<Order> getOrdersByUserId(@PathVariable Long userId) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getUserId, userId)
               .orderByDesc(Order::getCreateTime);
        return orderService.list(wrapper);
    }

    @GetMapping("/listByStatus/{status}")
    public List<Order> getOrdersByStatus(@PathVariable Integer status) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getStatus, status)
               .orderByDesc(Order::getCreateTime);
        return orderService.list(wrapper);
    }
}