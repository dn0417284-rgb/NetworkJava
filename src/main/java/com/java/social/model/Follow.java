package com.java.social.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "follows")
public class Follow {

    @Embeddable//khóa chính
    public static class FollowId implements Serializable {

        @Column(name = "following_user_id")
        private Integer followingUserId;

        @Column(name = "followed_user_id")
        private Integer followedUserId;

        public FollowId() {}

        public FollowId(Integer followingUserId, Integer followedUserId) {
            this.followingUserId = followingUserId;
            this.followedUserId = followedUserId;
        }

        public Integer getFollowingUserId() {
            return followingUserId;
        }

        public void setFollowingUserId(Integer followingUserId) {
            this.followingUserId = followingUserId;
        }

        public Integer getFollowedUserId() {
            return followedUserId;
        }

        public void setFollowedUserId(Integer followedUserId) {
            this.followedUserId = followedUserId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof FollowId)) return false;
            FollowId that = (FollowId) o;
            return Objects.equals(followingUserId, that.followingUserId)
                    && Objects.equals(followedUserId, that.followedUserId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(followingUserId, followedUserId);
        }
    }

    @EmbeddedId
    private FollowId id;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Follow() {}

    public FollowId getId() {
        return id;
    }

    public void setId(FollowId id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}