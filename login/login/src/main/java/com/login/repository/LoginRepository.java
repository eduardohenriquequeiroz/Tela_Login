package com.login.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.login.entity.LoginEntity;

public interface LoginRepository extends JpaRepository<LoginEntity, Long> {

	Optional<LoginEntity> findByUsernameAndPassword(String username, String password);

	Optional<LoginEntity> findByUsername(String username);
}