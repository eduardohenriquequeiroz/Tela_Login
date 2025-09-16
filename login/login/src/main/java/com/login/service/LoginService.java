package com.login.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.login.entity.LoginEntity;
import com.login.repository.LoginRepository;

@Service
public class LoginService {

	private final LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}

	public List<LoginEntity> getAIIUsers() {
		return loginRepository.findAll();
	}

	public LoginEntity getUserById(Long id) {
		return loginRepository.findById(id).orElse(null);
	}

	public LoginEntity createUser(LoginEntity loginEntity) {

		if (loginRepository.findByUsername(loginEntity.getUsername()).isPresent()) {
			throw new RuntimeException("Username já existe");
		}
		return loginRepository.save(loginEntity);
	}

	public Optional<LoginEntity> login(String username, String password) {
		return loginRepository.findByUsernameAndPassword(username, password);
	}

	public void deleteUser(Long id) {
		loginRepository.deleteById(id);
	}
}