package com.pro_25_y2_s2_004.service.impl;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.pro_25_y2_s2_004.entity.PermissionEntity;
import com.pro_25_y2_s2_004.repository.PermissionRepository;
import com.pro_25_y2_s2_004.service.PermissionService;

@Service
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository repository;

    public PermissionServiceImpl(PermissionRepository repository) { this.repository = repository; }
    @Override public PermissionEntity create(PermissionEntity permission) { return repository.save(permission); }
    @Override public PermissionEntity update(int id, PermissionEntity permission) {
        PermissionEntity existing = getById(id);
        existing.setName(permission.getName());
        existing.setDescription(permission.getDescription());
        return repository.save(existing);
    }
    @Override public PermissionEntity getById(int id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Permission not found: " + id));
    }
    @Override public List<PermissionEntity> getAll() { return repository.findAll(); }
    @Override public Page<PermissionEntity> getPage(Pageable pageable) { return repository.findAll(pageable); }
    @Override public List<PermissionEntity> getAllByRoleId(int roleId) { return repository.findAllByRoleId(roleId); }
    @Override public void delete(int id) { repository.delete(getById(id)); }
}
