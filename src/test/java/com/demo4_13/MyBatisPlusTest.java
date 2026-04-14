package com.demo4_13;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.demo4_13.mybatiasplus.MybatisPlusApplication;
import com.demo4_13.mybatiasplus.mapper.UserMapper;
import com.demo4_13.mybatiasplus.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@SpringBootTest(classes = MybatisPlusApplication.class)
public class MyBatisPlusTest {
    
    @Autowired
    private UserMapper userMapper;
    
    //测试增加
    @Test
    public void testAdd(){
        User user = new User();
        user.setName("张三");
        user.setAge(18);
        user.setEmail("zhangsan@qq.com");
        int rs = userMapper.insert(user);
        System.out.println("测试结果："+rs);
        System.out.println(user.getId());
    }
    //批量增加
    @Test
    public void testAddBatch(){
        List<User> users = Arrays.asList(
                new User(null, "王五", 22, "wangwu@qq.com"),
                new User(null, "赵六", 25, "zhaoliu@qq.com"),
                new User(null, "孙七", 20, "sunqi@qq.com"),
                new User(null, "周八", 28, "zhouba@qq.com"),
                new User(null, "吴九", 23, "wujiu@qq.com")
        );

        for (User user : users) {
            userMapper.insert(user);
        }
        System.out.println("批量添加完成，共" + users.size() + "条");
    }


    //测试删除
    @Test
    public void testDelete(){
        /**
         *  1、根据id删除信息
         *    DELETE FROM user WHERE id=?
         */
//        int rs = userMapper.deleteById(5L);
//        System.out.println("测试结果："+rs);
        /**
         * 2、根据map集合中所设置的条件删除用户信息
         * DELETE FROM user WHERE name = ? AND age = ?
         */
//        HashMap<String, Object> map = new HashMap<>();
//        map.put("name","张三");
//        map.put("age",18);
//        int rs = userMapper.deleteByMap(map);
//        System.out.println(rs);

        /**
         *  通过多个id实现批量删除
         *  DELETE FROM user WHERE id IN ( ? , ? , ? )
         */
        List<Long> list = Arrays.asList(5L,6L);
        int rs = userMapper.deleteBatchIds(list);
        System.out.println(rs);
    }

    @Test
    public void testUpdate(){
        User user = new User();
        user.setId(4L);
        user.setName("李四");
        user.setEmail("lisi@qq.com");
        int rs = userMapper.updateById(user);
        System.out.println("测试结果："+rs);
    }

    @Test
    public void testUpdateIdByName(){
        UpdateWrapper<User> wrapper = new UpdateWrapper<>();
        wrapper.eq("name", "张三")
                .set("id", 9L);

        int rs = userMapper.update(null, wrapper);
        System.out.println("测试结果：" + rs);
    }

    @Test
    public void testSelect(){
        User user = userMapper.selectById(1L);
        System.out.println(user);

    }
}
