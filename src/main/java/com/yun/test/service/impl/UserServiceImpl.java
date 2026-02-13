package com.yun.test.service.impl;

import com.yun.test.entrty.User;
import com.yun.test.service.UserService;
import com.yun.test.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;


    @Override
    public String getUser() {
        User user = userMapper.selectById(1);

        return user.toString();
    }
}




