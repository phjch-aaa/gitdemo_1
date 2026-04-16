package com.demo4_13.mybatiasplus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.demo4_13.mybatiasplus.pojo.User;
import com.demo4_13.mybatiasplus.pojo.UserOrderVO;

public interface UserService extends IService<User> {
    
    UserOrderVO getUserWithOrdersByXml(Long userId);
}
