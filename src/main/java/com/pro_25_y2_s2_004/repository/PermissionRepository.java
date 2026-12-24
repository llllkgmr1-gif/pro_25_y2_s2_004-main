package com.pro_25_y2_s2_004.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.pro_25_y2_s2_004.entity.PermissionEntity;

public interface PermissionRepository extends JpaRepository<PermissionEntity, Integer> {
    @Query(value = "SELECT p.* FROM permission p JOIN role_permission rp ON rp.permission_id = p.id WHERE rp.role_id = :roleId", nativeQuery = true)
    List<PermissionEntity> findAllByRoleId(@Param("roleId") int roleId);
}
