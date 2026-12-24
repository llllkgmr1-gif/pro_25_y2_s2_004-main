package com.pro_25_y2_s2_004.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.pro_25_y2_s2_004.entity.RoleUserEntity;

public interface RoleUserService {
    RoleUserEntity create(RoleUserEntity value);
    RoleUserEntity update(int id, RoleUserEntity value);
    RoleUserEntity getById(int id);
    List<RoleUserEntity> getAll();
    Page<RoleUserEntity> getPage(Pageable pageable);
    List<RoleUserEntity> getByUserId(int userId);
    void delete(int id);
}
