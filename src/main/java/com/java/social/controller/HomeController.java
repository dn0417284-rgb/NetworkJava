package com.java.social.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.java.social.model.Post;
import com.java.social.service.HomeService;

@Controller
@RequestMapping("/home")

public class HomeController {
	private HomeService hs=new HomeService();

	@GetMapping("/{id}")
	public String newfeed(@PathVariable("id") int id, Model model) {
		List<Post> lists= hs.newFeed(id);
		model.addAttribute("list_post", lists);
		return "home";
	}

	@GetMapping("/test")
	@ResponseBody
	public String test() {
		return "WORKING";
	}

}
