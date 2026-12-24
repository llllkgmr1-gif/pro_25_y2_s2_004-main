package com.pro_25_y2_s2_004.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pro_25_y2_s2_004.entity.RolePermissionEntity;

public interface RolePermissionRepository extends JpaRepository<RolePermissionEntity, Integer> {
    List<RolePermissionEntity> findByRoleId(int roleId);
}
