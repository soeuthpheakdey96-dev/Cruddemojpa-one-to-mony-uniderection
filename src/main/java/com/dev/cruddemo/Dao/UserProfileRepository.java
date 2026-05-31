package com.dev.cruddemo.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dev.cruddemo.Entity.UserProfile;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

}
