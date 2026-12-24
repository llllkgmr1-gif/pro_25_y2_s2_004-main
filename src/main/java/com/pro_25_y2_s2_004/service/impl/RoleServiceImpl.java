package com.pro_25_y2_s2_004.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.pro_25_y2_s2_004.entity.RoleEntity;
import com.pro_25_y2_s2_004.repository.RoleRepository;
import com.pro_25_y2_s2_004.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {
    
    private final RoleRepository roleRepository;
    
    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public   List<RoleEntity> getAllRoles() {
        // Implementation for retrieving all roles
        return roleRepository.findAll();
    }
    @Override
    public Page<RoleEntity> getDataPagination(Pageable pageable) {
        return roleRepository.findAll(pageable);
    }

    @Override
    public List<RoleEntity> getAllByUserId(int userId) {
        return roleRepository.findAllByUserId(userId);
    }

    @Override
    public RoleEntity create(RoleEntity roleEntity) {
        return roleRepository.save(roleEntity);

    }

    @Override
    public RoleEntity getById(int id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Role not found: " + id));
    }

    @Override
    public RoleEntity update(int id, RoleEntity roleEntity) {
        
        RoleEntity existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Role not found: " + id));

        existingRole.setName(roleEntity.getName());
        existingRole.setDescription(roleEntity.getDescription());
        return roleRepository.save(existingRole);
    }

    @Override
    public void delete(int id) {
        RoleEntity existingRole = roleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Role not found: " + id));
        roleRepository.delete(existingRole);
    }

}
