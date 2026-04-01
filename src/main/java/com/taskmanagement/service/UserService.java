package com.taskmanagement.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.taskmanagement.entity.UserEntity;

public interface UserService {
	
	UserEntity saveUser(UserEntity user);
	UserEntity findByEmailAndPassword(String email, String password);
	UserEntity findById(Integer id);
}
