package com.miaoqichao.core.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.miaoqichao.dao.entity.User;

public interface UserService extends IService<User> {
    User getUserByUsername(String username);
}
