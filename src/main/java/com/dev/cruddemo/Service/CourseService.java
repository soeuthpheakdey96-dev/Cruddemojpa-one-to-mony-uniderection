package com.dev.cruddemo.Service;

import com.dev.cruddemo.Entity.Course;

public interface CourseService {

	Course save(Course thecourse);
	
	Course findCourseById(int id);
	
	void saveCourseforReview(Course thecourse);
}
