package com.pro_25_y2_s2_004.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.pro_25_y2_s2_004.entity.RolePermissionEntity;

public interface RolePermissionService {
    RolePermissionEntity create(RolePermissionEntity value);
    RolePermissionEntity update(int id, RolePermissionEntity value);
    RolePermissionEntity getById(int id);
    List<RolePermissionEntity> getAll();
    Page<RolePermissionEntity> getPage(Pageable pageable);
    List<RolePermissionEntity> getByRoleId(int roleId);
    void delete(int id);
}
