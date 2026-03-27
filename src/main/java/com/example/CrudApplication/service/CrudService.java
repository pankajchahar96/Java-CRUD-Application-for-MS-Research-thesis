package com.example.CrudApplication.service;

import com.example.CrudApplication.entity.User;
import com.example.CrudApplication.repository.UserRepository;
import com.example.CrudApplication.util.CsvLogger;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CrudService {

    private final UserRepository repository;

    public CrudService(UserRepository repository) {
        this.repository = repository;
    }

    public long createUser(User user) {
        long start = System.nanoTime();
        repository.save(user);
        long end = System.nanoTime();

        long time = (end - start) / 1_000_000;
        CsvLogger.log("CREATE", time);
        return time;
    }

    public long readUsers() {
        long start = System.nanoTime();
        List<User> users = repository.findAll();
        int size = users.size(); // prevents JVM optimization
        long end = System.nanoTime();

        long time = (end - start) / 1_000_000;
        CsvLogger.log("READ", time);
        return time;
    }

    public long updateUser(Long id, User newUser) {
        long start = System.nanoTime();

        User user = repository.findById(id).orElseThrow();
        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());
        user.setAddress(newUser.getAddress());
        repository.save(user);

        long end = System.nanoTime();

        long time = (end - start) / 1_000_000;
        CsvLogger.log("UPDATE", time);
        return time;
    }

    public long deleteUser(Long id) {
        long start = System.nanoTime();
        repository.deleteById(id);
        long end = System.nanoTime();

        long time = (end - start) / 1_000_000;
        CsvLogger.log("DELETE", time);
        return time;
    }
}