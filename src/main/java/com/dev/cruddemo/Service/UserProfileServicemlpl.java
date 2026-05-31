package com.dev.cruddemo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dev.cruddemo.Dao.UserProfileRepository;
import com.dev.cruddemo.Entity.UserProfile;

import jakarta.transaction.Transactional;
import tools.jackson.databind.json.JsonMapper;



@Service
public class UserProfileServicemlpl implements UserProfileService{
	
	private UserProfileRepository userProfileRepository;
	
	private JsonMapper jsonMapper;

	@Autowired
	public UserProfileServicemlpl(UserProfileRepository userProfileRepository,JsonMapper jsonMapper) {
		this.jsonMapper = jsonMapper;
		this.userProfileRepository = userProfileRepository;
	}

	@Override
	public UserProfile save(UserProfile theprofile) {
		
		return userProfileRepository.save(theprofile);	
	}

	@Override
	public List<UserProfile> getAllUserProfile() {
	
		return userProfileRepository.findAll();
	}

	@Override
	@Transactional
	public UserProfile gerUserProfileById(long id) {
		Optional<UserProfile>result = userProfileRepository.findById(id);
		
		UserProfile userProfile = null;
		
		if (result.isPresent()) {
			userProfile = result.get();
		}else {
			throw new RuntimeException("Did not find UserProfile id - " + id);
	}
		return userProfile;
	}

	@Override
	@Transactional
	public void deleteUserProfile(long id) {
		
		userProfileRepository.deleteById(id);
	}

}
