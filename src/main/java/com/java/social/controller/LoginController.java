package com.java.social.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.java.social.model.User;
import com.java.social.service.LoginService;

@Controller
@RequestMapping("/login")
public class LoginController {
	private LoginService ls=new LoginService();
	
	@GetMapping
	public String showLoginPage(){

	    return "login";
	}
	@PostMapping
	public String login(@RequestParam("userName") String userName,@RequestParam("password") String password,Model model) {
		User user=ls.login(userName, password);
		if(user!=null) {
			model.addAttribute("user",user);
			int id=user.getId();
			return "redirect:/home/"+id;
		}
		model.addAttribute("mess","Tài khoản hoặc mật khẩu không đúng");
		return "login";
	}

}
