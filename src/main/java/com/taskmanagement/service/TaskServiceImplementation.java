package com.taskmanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.taskmanagement.entity.TaskEntity;
import com.taskmanagement.entity.UserEntity;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;

@Service
public class TaskServiceImplementation implements TaskService{
	
	@Autowired
	private TaskRepository taskRepository;
	
	@Autowired
	private UserRepository userRepository;;
	
	@Override
	public TaskEntity saveTask(TaskEntity task, UserEntity user) {
		task.setUser(user);
		UserEntity savedUser= userRepository.save(user);
		TaskEntity savedTask= taskRepository.save(task);
		return savedTask;
	}

	@Override
	public List<TaskEntity> findByUser(UserEntity user) {
		List<TaskEntity> tasks=taskRepository.findByUser(user);
		return tasks;
	}

}
