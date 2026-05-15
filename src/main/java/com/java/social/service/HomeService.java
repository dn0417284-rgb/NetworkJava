package com.java.social.service;

import java.util.ArrayList;
import java.util.List;

import com.java.social.model.Post;
import com.java.social.model.User;
import com.java.social.repository.PostRepository;
import com.java.social.repository.UserRepository;

public class HomeService {
	PostRepository pr=new PostRepository();
	UserRepository ur=new UserRepository();
	
	public List<Post> newFeed(int id) {
		List<Post> list_post=new ArrayList<Post>();
		User user=ur.findById(id);
		if(user == null) {
	        return list_post;
	    }

	    if(user.getRole().equalsIgnoreCase("admin")) {
	        list_post = pr.getAllPost();
	    }

	    else if(user.getRole().equalsIgnoreCase("user")) {
	        list_post = pr.getNewsFeed(id);
	    }

	    return list_post;
		
	}

}
