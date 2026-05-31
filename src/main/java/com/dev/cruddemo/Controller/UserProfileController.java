package com.dev.cruddemo.Controller;

import java.util.List;


import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev.cruddemo.Entity.UserProfile;
import com.dev.cruddemo.Service.UserProfileService;

import tools.jackson.databind.json.JsonMapper;

@RestController
@RequestMapping("/api/userProfile")
public class UserProfileController {

	
    private UserProfileService userProfileService;
    private JsonMapper jsonMapper;

    public UserProfileController(UserProfileService userProfileService,JsonMapper jsonMapper) {
    	this.jsonMapper = jsonMapper;
    	this.userProfileService = userProfileService;
    }
    

    @PostMapping
    public UserProfile save(@RequestBody UserProfile userprofile) {
    	
    	UserProfile thepro = userProfileService.save(userprofile);
    	
		return thepro;

        
    }

    
    // GET ALL USERS
    @GetMapping
    public List<UserProfile> getAllUserProfile() {

        return userProfileService.getAllUserProfile();
    }

    
    // GET USER BY ID
    @GetMapping("/{id}")
    public UserProfile getUserProfileById(@PathVariable long id) {

        return userProfileService.gerUserProfileById(id);
    }

    
    // DELETE USER
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable long id) {

    	userProfileService.deleteUserProfile(id);

        return "User deleted successfully";
    }

}


