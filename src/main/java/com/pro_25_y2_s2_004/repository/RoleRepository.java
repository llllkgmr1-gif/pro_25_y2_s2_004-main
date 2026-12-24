package com.pro_25_y2_s2_004.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pro_25_y2_s2_004.entity.RoleEntity;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Integer> {

    @Query(value = "SELECT r.* FROM role r JOIN role_user ru ON ru.role_id = r.id WHERE ru.user_id = :userId", nativeQuery = true)
    List<RoleEntity> findAllByUserId(@Param("userId") int userId);

}
