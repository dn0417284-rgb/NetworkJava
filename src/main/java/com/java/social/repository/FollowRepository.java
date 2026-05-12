package com.java.social.repository;

import org.springframework.stereotype.Repository;

import com.java.social.model.Follow;
import com.java.social.utils.JPAUtils;

import jakarta.persistence.EntityManager;
@Repository
public class FollowRepository {
	public void follow(int followerId, int followedId) {
	    EntityManager em = JPAUtils.getEntityManager();
	    em.getTransaction().begin();

	    Follow f = new Follow();
	    Follow.FollowId id = new Follow.FollowId(followerId, followedId);
	    f.setId(id);

	    em.persist(f);
	    em.persist(f);

	    em.getTransaction().commit();
	    em.close();
	}

}
