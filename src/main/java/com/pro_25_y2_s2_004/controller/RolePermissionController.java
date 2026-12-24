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
import com.pro_25_y2_s2_004.entity.RolePermissionEntity;
import com.pro_25_y2_s2_004.service.RolePermissionService;

@RestController
@RequestMapping("/role-permissions")
public class RolePermissionController {
    private final RolePermissionService service;
    public RolePermissionController(RolePermissionService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public RolePermissionEntity create(@RequestBody RolePermissionEntity value) { return service.create(value); }
    @PutMapping("/{id}")
    public RolePermissionEntity update(@PathVariable int id, @RequestBody RolePermissionEntity value) { return service.update(id, value); }
    @GetMapping("/{id}")
    public RolePermissionEntity getById(@PathVariable int id) { return service.getById(id); }
    @GetMapping("/all")
    public List<RolePermissionEntity> getAll() { return service.getAll(); }
    @GetMapping("/pagination")
    public Page<RolePermissionEntity> getPage(@PageableDefault(size = 10) Pageable pageable) { return service.getPage(pageable); }
    @GetMapping("/by-role/{roleId}")
    public List<RolePermissionEntity> getByRoleId(@PathVariable int roleId) { return service.getByRoleId(roleId); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) { service.delete(id); }
}
