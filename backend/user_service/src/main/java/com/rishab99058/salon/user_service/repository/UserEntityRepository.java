package com.rishab99058.salon.user_service.repository;

import com.rishab99058.salon.user_service.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserEntityRepository extends JpaRepository<UserEntity, String> {

    Page<UserEntity> findAll(Pageable pageable);
}
