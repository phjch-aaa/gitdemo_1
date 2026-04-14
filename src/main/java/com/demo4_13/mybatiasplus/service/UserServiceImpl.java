package com.demo4_13.mybatiasplus.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo4_13.mybatiasplus.mapper.UserMapper;
import com.demo4_13.mybatiasplus.pojo.User;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}
