package com.pro_25_y2_s2_004.service.impl;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.pro_25_y2_s2_004.entity.UserEntity;
import com.pro_25_y2_s2_004.repository.UserRepository;
import com.pro_25_y2_s2_004.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) { this.repository = repository; }
    @Override public UserEntity create(UserEntity user) { return repository.save(user); }
    @Override public UserEntity update(int id, UserEntity user) {
        UserEntity existing = getById(id);
        existing.setNickName(user.getNickName());
        existing.setUsername(user.getUsername());
        if (user.getPassword() != null && !user.getPassword().isBlank()) existing.setPassword(user.getPassword());
        existing.setAccountNonExpired(user.isAccountNonExpired());
        existing.setAccountNonLocked(user.isAccountNonLocked());
        existing.setCredentialsNonExpired(user.isCredentialsNonExpired());
        existing.setEnabled(user.isEnabled());
        return repository.save(existing);
    }
    @Override public UserEntity getById(int id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found: " + id));
    }
    @Override public List<UserEntity> getAll() { return repository.findAll(); }
    @Override public Page<UserEntity> getPage(Pageable pageable) { return repository.findAll(pageable); }
    @Override public void delete(int id) { repository.delete(getById(id)); }
}
