package com.java.social.service;

import com.java.social.model.User;
import com.java.social.repository.UserRepository;

public class LoginService {
	private UserRepository ur=new UserRepository();
	public User login(String userName, String password) {
		User user= ur.login(userName);
		if(user!=null) {
			if(password.equals(user.getPassword()))
				return user;
		}
		return null;
	}

}
