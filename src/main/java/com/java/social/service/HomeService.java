package com.java.social.service;

import java.util.ArrayList;
import java.util.List;

import com.java.social.model.Post;
import com.java.social.repository.PostRepository;

public class HomeService {
	PostRepository pr=new PostRepository();
	
	public List<Post> newfeed(int id) {
		List<Post> list_post=new ArrayList<Post>();
		list_post=pr.getNewsFeed(id);
		return list_post;
		
	}

}
