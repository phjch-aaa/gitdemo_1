package com.demo4_13.mybatiasplus.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo4_13.mybatiasplus.mapper.OrderMapper;
import com.demo4_13.mybatiasplus.pojo.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
}