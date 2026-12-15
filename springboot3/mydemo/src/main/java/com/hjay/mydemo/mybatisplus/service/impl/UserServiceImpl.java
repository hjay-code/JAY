package com.hjay.mydemo.mybatisplus.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hjay.mydemo.mybatisplus.entity.User;
import com.hjay.mydemo.mybatisplus.mapper.UserMapper;
import com.hjay.mydemo.mybatisplus.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}

