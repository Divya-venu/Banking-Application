package com.bank.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.entity.User;
import com.bank.exception.UserNotFoundException;
import com.bank.repository.UserRepository;
import com.bank.service.IUserService;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository repo;

    @Override
    public User addUser(User user) {
        return repo.save(user);
    }

    @Override
    public User login(User user) {
        User u = repo.findByUsernameAndPassword(
                user.getUsername(), user.getPassword());

        if (u == null) {
            throw new UserNotFoundException("Invalid username or password");
        }
        return u;
    }

    @Override
    public boolean logout() {
        return true;
    }
}
