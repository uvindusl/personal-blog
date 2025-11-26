package com.uvindu.spring_boot.spring_boot_test.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uvindu.spring_boot.spring_boot_test.Entity.User;
import com.uvindu.spring_boot.spring_boot_test.Service.UserService;

import java.util.List;

@RestController
public class UserController{

	@Autowired
	private UserService userService;

	@GetMapping("/users")
	public List<User> getUsers(){
		return userService.getUsers();
	}
}
