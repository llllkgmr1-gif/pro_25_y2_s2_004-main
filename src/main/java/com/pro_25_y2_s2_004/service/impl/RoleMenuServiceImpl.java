package com.pro_25_y2_s2_004.service.impl;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.pro_25_y2_s2_004.entity.RoleMenuEntity;
import com.pro_25_y2_s2_004.repository.RoleMenuRepository;
import com.pro_25_y2_s2_004.service.RoleMenuService;

@Service
public class RoleMenuServiceImpl implements RoleMenuService {
    private final RoleMenuRepository repository;
    public RoleMenuServiceImpl(RoleMenuRepository repository) { this.repository = repository; }
    @Override public RoleMenuEntity create(RoleMenuEntity value) { return repository.save(value); }
    @Override public RoleMenuEntity update(int id, RoleMenuEntity value) {
        RoleMenuEntity existing = getById(id);
        existing.setRoleId(value.getRoleId());
        existing.setMenuId(value.getMenuId());
        return repository.save(existing);
    }
    @Override public RoleMenuEntity getById(int id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Role-menu entry not found: " + id)); }
    @Override public List<RoleMenuEntity> getAll() { return repository.findAll(); }
    @Override public Page<RoleMenuEntity> getPage(Pageable pageable) { return repository.findAll(pageable); }
    @Override public void delete(int id) { repository.delete(getById(id)); }
}
