package com.taskmanagement.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taskmanagement.entity.UserEntity;
import com.taskmanagement.repository.UserRepository;

@Service
public class UserServiceImplementation implements UserService{

	@Autowired
	private UserRepository userrepo;

	@Override
	public UserEntity saveUser(UserEntity user) {
		UserEntity saveduser= userrepo.save(user);
		return saveduser;
	}

	@Override
	public UserEntity findByEmailAndPassword(String email, String password) {
		UserEntity user= userrepo.findByEmailAndPassword(email, password);
		return user;
	}

	@Override
	public UserEntity findById(Integer id) {
		UserEntity user= userrepo.findById(id).orElseThrow(()-> new RuntimeException("USER NOT FOUND"));
		return user;
	}
	
	
	
}
