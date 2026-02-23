package com.bank.service;

import com.bank.entity.User;

public interface IUserService {
    User addUser(User user);
    User login(User user);
    boolean logout();
}
