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
import com.pro_25_y2_s2_004.entity.RoleUserEntity;
import com.pro_25_y2_s2_004.service.RoleUserService;

@RestController
@RequestMapping("/role-users")
public class RoleUserController {
    private final RoleUserService service;
    public RoleUserController(RoleUserService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public RoleUserEntity create(@RequestBody RoleUserEntity value) { return service.create(value); }
    @PutMapping("/{id}")
    public RoleUserEntity update(@PathVariable int id, @RequestBody RoleUserEntity value) { return service.update(id, value); }
    @GetMapping("/{id}")
    public RoleUserEntity getById(@PathVariable int id) { return service.getById(id); }
    @GetMapping("/all")
    public List<RoleUserEntity> getAll() { return service.getAll(); }
    @GetMapping("/pagination")
    public Page<RoleUserEntity> getPage(@PageableDefault(size = 10) Pageable pageable) { return service.getPage(pageable); }
    @GetMapping("/by-user/{userId}")
    public List<RoleUserEntity> getByUserId(@PathVariable int userId) { return service.getByUserId(userId); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) { service.delete(id); }
}
