package com.java.social.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.java.social.service.HomeService;

@Controller
@RequestMapping("/home")

public class HomeController {
	private HomeService hs=new HomeService();

	@GetMapping("/{id}")
	@ResponseBody
	public String newfeed(@PathVariable("id") int id, Model model) {
		
		return "chay toi day" + id;
	}

	@GetMapping("/test")
	@ResponseBody
	public String test() {
		return "WORKING";
	}

}
