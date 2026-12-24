package com.pro_25_y2_s2_004.controller;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.pro_25_y2_s2_004.entity.UserEntity;
import com.pro_25_y2_s2_004.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserEntity create(@RequestBody UserEntity user) { return service.create(user); }
    @PutMapping("/{id}")
    public UserEntity update(@PathVariable int id, @RequestBody UserEntity user) { return service.update(id, user); }
    @GetMapping("/{id}")
    public UserEntity getById(@PathVariable int id) { return service.getById(id); }
    @GetMapping("/all")
    public List<UserEntity> getAll() { return service.getAll(); }
    @GetMapping("/pagination")
    public Page<UserEntity> getPage(@PageableDefault(size = 10) Pageable pageable) { return service.getPage(pageable); }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) { service.delete(id); }
}
