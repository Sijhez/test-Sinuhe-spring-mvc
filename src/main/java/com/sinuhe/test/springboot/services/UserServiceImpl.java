package com.sinuhe.test.springboot.services;

import com.sinuhe.test.springboot.entities.User;
import com.sinuhe.test.springboot.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    //INcluimos repository para las operaciones CRUD
    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<User> findAll() {
        //READ
        return ((List<User>) this.repository.findAll());
    }

    @Override
    public Optional<User> findById(Long id) {
        //READ
        return Optional.empty();
    }

    @Override
    public User save(User user) {
        //CREATE o UPDATE
        return this.repository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        //DELETE
    }
}
