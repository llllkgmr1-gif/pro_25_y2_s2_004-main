package com.pro_25_y2_s2_004.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pro_25_y2_s2_004.entity.RoleEntity;
import com.pro_25_y2_s2_004.service.RoleService;




@RestController
@RequestMapping("/roles")
public class RoleController {


    // Call service method to get all roles
    // RoleService roleService = new RoleServiceImpl();
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping("/all")
    public List<RoleEntity> getAllRoles() {
        // Implementation for retrieving all roles
        return roleService.getAllRoles();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleEntity createRole(@RequestBody RoleEntity entity) {
        return roleService.create(entity);
    }

    @GetMapping("/{id}")
    public RoleEntity getRole(@PathVariable int id) {
        return roleService.getById(id);
    }

    @GetMapping("/by-user/{userId}")
    public List<RoleEntity> getAllDataRoleByUserId(@PathVariable int userId) {
        return roleService.getAllByUserId(userId);
    }

    @PutMapping("/{id}")
    public RoleEntity updateRole(@PathVariable int id, @RequestBody RoleEntity entity) {
        return roleService.update(id, entity);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRole(@PathVariable int id) {
        roleService.delete(id);
    }
    @GetMapping("/pagination")
    public Page<RoleEntity> getDataPagination(
        @PageableDefault(size = 10) Pageable pageable) {

    return roleService.getDataPagination(pageable);
}
    

    


}
