package com.demo4_13.mybatiasplus.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo4_13.mybatiasplus.mapper.UserMapper;
import com.demo4_13.mybatiasplus.pojo.User;
import com.demo4_13.mybatiasplus.pojo.UserOrderVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserOrderVO getUserWithOrdersByXml(Long userId) {
        List<UserOrderVO> list = userMapper.getUserWithOrdersByXml(userId);
        return list.isEmpty() ? null : list.get(0);
    }
}
