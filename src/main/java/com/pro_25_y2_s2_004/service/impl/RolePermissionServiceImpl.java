package com.pro_25_y2_s2_004.service.impl;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.pro_25_y2_s2_004.entity.RolePermissionEntity;
import com.pro_25_y2_s2_004.repository.RolePermissionRepository;
import com.pro_25_y2_s2_004.service.RolePermissionService;

@Service
public class RolePermissionServiceImpl implements RolePermissionService {
    private final RolePermissionRepository repository;
    public RolePermissionServiceImpl(RolePermissionRepository repository) { this.repository = repository; }
    @Override public RolePermissionEntity create(RolePermissionEntity value) { return repository.save(value); }
    @Override public RolePermissionEntity update(int id, RolePermissionEntity value) {
        RolePermissionEntity existing = getById(id);
        existing.setRoleId(value.getRoleId());
        existing.setPermissionId(value.getPermissionId());
        return repository.save(existing);
    }
    @Override public RolePermissionEntity getById(int id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role-permission entry not found: " + id)); }
    @Override public List<RolePermissionEntity> getAll() { return repository.findAll(); }
    @Override public Page<RolePermissionEntity> getPage(Pageable pageable) { return repository.findAll(pageable); }
    @Override public List<RolePermissionEntity> getByRoleId(int roleId) { return repository.findByRoleId(roleId); }
    @Override public void delete(int id) { repository.delete(getById(id)); }
}
