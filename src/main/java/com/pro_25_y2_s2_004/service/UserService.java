package com.pro_25_y2_s2_004.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.pro_25_y2_s2_004.entity.UserEntity;

public interface UserService {
    UserEntity create(UserEntity user);
    UserEntity update(int id, UserEntity user);
    UserEntity getById(int id);
    List<UserEntity> getAll();
    Page<UserEntity> getPage(Pageable pageable);
    void delete(int id);
}
