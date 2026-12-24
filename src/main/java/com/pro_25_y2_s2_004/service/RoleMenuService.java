package com.pro_25_y2_s2_004.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.pro_25_y2_s2_004.entity.RoleMenuEntity;

public interface RoleMenuService {
    RoleMenuEntity create(RoleMenuEntity value);
    RoleMenuEntity update(int id, RoleMenuEntity value);
    RoleMenuEntity getById(int id);
    List<RoleMenuEntity> getAll();
    Page<RoleMenuEntity> getPage(Pageable pageable);
    void delete(int id);
}
