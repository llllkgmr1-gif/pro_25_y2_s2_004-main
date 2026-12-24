package com.pro_25_y2_s2_004.service.impl;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.pro_25_y2_s2_004.entity.RoleUserEntity;
import com.pro_25_y2_s2_004.repository.RoleUserRepository;
import com.pro_25_y2_s2_004.service.RoleUserService;

@Service
public class RoleUserServiceImpl implements RoleUserService {
    private final RoleUserRepository repository;
    public RoleUserServiceImpl(RoleUserRepository repository) { this.repository = repository; }
    @Override public RoleUserEntity create(RoleUserEntity value) { return repository.save(value); }
    @Override public RoleUserEntity update(int id, RoleUserEntity value) {
        RoleUserEntity existing = getById(id);
        existing.setRoleId(value.getRoleId());
        existing.setUserId(value.getUserId());
        return repository.save(existing);
    }
    @Override public RoleUserEntity getById(int id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role-user entry not found: " + id)); }
    @Override public List<RoleUserEntity> getAll() { return repository.findAll(); }
    @Override public Page<RoleUserEntity> getPage(Pageable pageable) { return repository.findAll(pageable); }
    @Override public List<RoleUserEntity> getByUserId(int userId) { return repository.findByUserId(userId); }
    @Override public void delete(int id) { repository.delete(getById(id)); }
}
