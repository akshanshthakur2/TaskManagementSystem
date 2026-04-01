package com.taskmanagement.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanagement.entity.TaskEntity;
import com.taskmanagement.entity.UserEntity;

public interface TaskService {
	TaskEntity saveTask(TaskEntity task, UserEntity user);
	List<TaskEntity> findByUser(UserEntity user);
}
