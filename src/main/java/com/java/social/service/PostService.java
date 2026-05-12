package com.java.social.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.java.social.model.Post;
import com.java.social.repository.PostRepository;

@Service
public class PostService {
	private PostRepository pr=new PostRepository();
	public List<Post> search(String keyword){
		return pr.findByTitleOrBodyContainingIgnoreCase(keyword);
	}

}
