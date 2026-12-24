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
import com.pro_25_y2_s2_004.entity.PermissionEntity;
import com.pro_25_y2_s2_004.service.PermissionService;

@RestController
@RequestMapping("/permissions")
public class PermissionController {
    private final PermissionService service;
    public PermissionController(PermissionService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PermissionEntity create(@RequestBody PermissionEntity permission) { return service.create(permission); }
    @PutMapping("/{id}")
    public PermissionEntity update(@PathVariable int id, @RequestBody PermissionEntity permission) { return service.update(id, permission); }
    @GetMapping("/{id}")
    public PermissionEntity getById(@PathVariable int id) { return service.getById(id); }
    @GetMapping("/all")
    public List<PermissionEntity> getAll() { return service.getAll(); }
    @GetMapping("/by-role/{roleId}")
    public List<PermissionEntity> getAllDataPermissionByRoleId(@PathVariable int roleId) { return service.getAllByRoleId(roleId); }
    @GetMapping("/pagination")
    public Page<PermissionEntity> getPage(@PageableDefault(size = 10) Pageable pageable) { return service.getPage(pageable); }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) { service.delete(id); }
}
