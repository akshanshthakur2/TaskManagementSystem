package com.taskmanagement.controller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.taskmanagement.entity.TaskEntity;
import com.taskmanagement.entity.UserEntity;
import com.taskmanagement.model.TaskModel;
import com.taskmanagement.service.TaskService;
import com.taskmanagement.service.TaskServiceImplementation;
import com.taskmanagement.service.UserService;
import com.taskmanagement.service.UserServiceImplementation;

import jakarta.servlet.http.HttpSession;

@Controller
public class TaskController {
	
	@Autowired
	private TaskServiceImplementation taskService;
	@Autowired
	private UserServiceImplementation userService;
	
	@GetMapping("/addTask")
	public String addTask() {
		return "addTask";
	}
	
	@PostMapping("/saveTask")
	public String saveTask(TaskModel taskmodel, HttpSession session, Model m) {
		TaskEntity task= new TaskEntity();
		BeanUtils.copyProperties(taskmodel, task);
		Integer user_id= (Integer)session.getAttribute("user_id");
		UserEntity user= userService.findById(user_id);
		TaskEntity savedTask =taskService.saveTask(task, user);
		
		if(savedTask!=null) {
			return "redirect:/home";
		}else {
			m.addAttribute("msg", "Task Not Added");
			return "addTask";
		}
		
	}
}
