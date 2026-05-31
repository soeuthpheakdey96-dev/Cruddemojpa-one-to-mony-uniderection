package com.dev.cruddemo.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.dev.cruddemo.Dao.CourseRepository;
import com.dev.cruddemo.Entity.Course;

import jakarta.transaction.Transactional;
import tools.jackson.databind.json.JsonMapper;

@Repository
public class CourseServicemlpl implements CourseService{

	
	private CourseRepository courseRepository;
	private JsonMapper jsonMapper; 
	
	@Autowired
	public CourseServicemlpl(CourseRepository courseRepository,JsonMapper jsonMapper) {
		
		this.courseRepository = courseRepository;
		this.jsonMapper = jsonMapper;
	}

	@Override
	public Course save(Course thecourse) {
		
		return courseRepository.save(thecourse);
	}

	@Override
	@Transactional
	public Course findCourseById(int id) {
		Optional<Course>result = courseRepository.findById(id);
		
		Course thecourse = null;
		
		if(result.isPresent()) {
			
			thecourse = result.get();
			
		}else {
			throw new RuntimeException("Did not find Course id - " + id);
	}
		
		return thecourse;
	}

	@Override
	public void saveCourseforReview(Course thecourse) {

		courseRepository.save(null);
		
	}

}
