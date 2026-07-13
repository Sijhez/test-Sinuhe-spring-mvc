package com.sinuhe.test.springboot.services;

import com.sinuhe.test.springboot.entities.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    List<User> findAll();
    Optional<User> findById(Long id);
    User save(User user);
    void deleteUser(Long id);

}
