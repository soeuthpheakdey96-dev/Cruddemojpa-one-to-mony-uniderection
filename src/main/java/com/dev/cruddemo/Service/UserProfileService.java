package com.dev.cruddemo.Service;

import java.util.List;

import com.dev.cruddemo.Entity.UserProfile;

public interface UserProfileService {
	
	UserProfile save(UserProfile theprofile);
	
	List<UserProfile> getAllUserProfile();
	
	UserProfile gerUserProfileById(long id);
	
	void deleteUserProfile(long id);

}
