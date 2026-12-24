package com.pro_25_y2_s2_004.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.pro_25_y2_s2_004.entity.PermissionEntity;

public interface PermissionService {
    PermissionEntity create(PermissionEntity permission);
    PermissionEntity update(int id, PermissionEntity permission);
    PermissionEntity getById(int id);
    List<PermissionEntity> getAll();
    Page<PermissionEntity> getPage(Pageable pageable);
    List<PermissionEntity> getAllByRoleId(int roleId);
    void delete(int id);
}
