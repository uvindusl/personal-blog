package com.uvindu.spring_boot.spring_boot_test.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.uvindu.spring_boot.spring_boot_test.Repository.UserRepository;
import com.uvindu.spring_boot.spring_boot_test.Entity.User;

import java.util.List;

@Service
public class UserService{

	@Autowired
	private UserRepository userRepository;

	public List<User> getUsers(){
		return userRepository.findAll();
	}
}
