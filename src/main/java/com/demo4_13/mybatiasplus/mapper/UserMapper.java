package com.demo4_13.mybatiasplus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.demo4_13.mybatiasplus.pojo.User;
import com.demo4_13.mybatiasplus.pojo.UserOrderVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper extends BaseMapper<User> {
    
    List<UserOrderVO> getUserWithOrdersByXml(@Param("userId") Long userId);
}
