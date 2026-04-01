package com.taskmanagement.controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.taskmanagement.entity.TaskEntity;
import com.taskmanagement.entity.UserEntity;
import com.taskmanagement.model.LoginCred;
import com.taskmanagement.model.UserModel;
import com.taskmanagement.repository.UserRepository;
import com.taskmanagement.service.TaskServiceImplementation;
import com.taskmanagement.service.UserService;
import com.taskmanagement.service.UserServiceImplementation;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

	@Autowired
	private TaskServiceImplementation taskService;
	
	@Autowired
	private UserServiceImplementation userservice;
	
	@GetMapping("/index")
	public String index() {
		return "index";
	}
	
	@GetMapping("/registerPage")
	public String registerPage() {
		return "registerPage";
	}
	
	@GetMapping("/loginPage")
	public String loginPage() {
		return "loginPage";
	}
	
	@GetMapping("/home")
	public String home(HttpSession session, Model m) {
		UserEntity user= userservice.findById((Integer)session.getAttribute("user_id"));
		List<TaskEntity> tasks= taskService.findByUser(user);
		m.addAttribute("tasks", tasks);
		return "home";
	}

	
	@PostMapping("/register")
	public String register(UserModel userModel, Model m) {
		UserEntity user= new UserEntity();
		BeanUtils.copyProperties(userModel, user);
		
		UserEntity savedUser= userservice.saveUser(user);
		if(savedUser!=null) {
			m.addAttribute("msg", "User Registered!");
			return "loginPage";
		}else {
			m.addAttribute("msg", "Registeration Unsuccessful!");
			return "registerPage";
		}
	}
	
	@PostMapping("/login")
	public String login(LoginCred loginCred, Model m, HttpSession session) {	
		
		UserEntity user =userservice.findByEmailAndPassword(loginCred.getEmail(), loginCred.getPassword());
		
		if(user!=null) {
			session.setAttribute("username", user.getUsername());
			session.setAttribute("user_id", user.getId());
			session.setAttribute("user", user);
			return "redirect:/home";
		}else {
			m.addAttribute("msg", "Login Failed");
			return "loginPage";
		}

	}
}
