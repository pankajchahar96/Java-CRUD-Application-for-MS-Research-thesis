package com.example.CrudApplication.controller;

import com.example.CrudApplication.entity.User;
import com.example.CrudApplication.service.CrudService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final CrudService service;

    public UserController(CrudService service) {
        this.service = service;
    }

    @PostMapping
    public long create(@RequestBody User user) {
        return service.createUser(user);
    }

    @GetMapping
    public long read() {
        return service.readUsers();
    }

    @PutMapping("/{id}")
    public long update(@PathVariable Long id, @RequestBody User user) {
        return service.updateUser(id, user);
    }

    @DeleteMapping("/{id}")
    public long delete(@PathVariable Long id) {
        return service.deleteUser(id);
    }
}

