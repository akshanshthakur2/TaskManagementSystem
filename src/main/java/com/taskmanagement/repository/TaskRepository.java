package com.taskmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.taskmanagement.entity.TaskEntity;
import com.taskmanagement.entity.UserEntity;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Integer> {
	List<TaskEntity> findByUser(UserEntity user);
}
