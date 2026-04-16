package com.demo4_13.mybatiasplus.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.demo4_13.mybatiasplus.pojo.User;
import com.demo4_13.mybatiasplus.pojo.UserOrderVO;
import com.demo4_13.mybatiasplus.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/add")
    public String addUser(User user) {
        boolean success = userService.save(user);
        return success ? "添加成功，ID：" + user.getId() : "添加失败";
    }
    
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        boolean success = userService.removeById(id);
        return success ? "删除成功" : "删除失败";
    }

    @DeleteMapping("/deleteByName/{name}")
    public String deleteUserByName(@PathVariable String name) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getName, name);
        boolean success = userService.remove(wrapper);
        return success ? "删除成功" : "删除失败";
    }

    @PutMapping("/update")
    public String updateUser(@RequestParam Long id, 
                             @RequestParam(required = false) String name,
                             @RequestParam(required = false) Integer age, 
                             @RequestParam(required = false) String email) {
        User user = new User();
        user.setId(id);
        user.setName(name);
        user.setAge(age);
        user.setEmail(email);
        boolean success = userService.updateById(user);
        return success ? "修改成功" : "修改失败";
    }
    //根据名字修改数据
    @PutMapping("/updateByName/{name}")
    public String updateUserByName(@RequestParam(required = false) Integer age,
                                   @RequestParam(required = false) String email,
                                   @PathVariable String name){
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getName, name);
        User updateUser = new User();
        updateUser.setAge(age);
        updateUser.setEmail(email);
        boolean success = userService.update(updateUser, wrapper);
        return success ? "修改成功" : "修改失败";
    }

    @GetMapping("/get/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @GetMapping("/list")
    public List<User> getAllUsers() {
        return userService.list();
    }

    @GetMapping("/search")
    public List<User> searchByName(@RequestParam String name) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getName, name);
        return userService.list(wrapper);
    }

    @GetMapping("/orders/xml/{userId}")
    public UserOrderVO getUserWithOrdersByXml(@PathVariable Long userId) {
        return userService.getUserWithOrdersByXml(userId);
    }
}
