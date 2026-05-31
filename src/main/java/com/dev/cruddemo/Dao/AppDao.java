package com.dev.cruddemo.Dao;

import com.dev.cruddemo.Entity.Course;
import com.dev.cruddemo.Entity.Instructor;
import com.dev.cruddemo.Entity.InstructorDetail;

public interface AppDao {
	
	void save(Instructor theinstructor);
	
	Instructor findInstructorById(int theId);
	
	void deleteInstructorbyId(int theid);

	InstructorDetail findInstructorDetailById(int theid);
	
	void deleteInstructorDetailById(int theId);
	
	Course findCourseById(int id);
	
	void update(Instructor theinstructor);
	
	void update(Course tempCourse);
	
	void deleteCourseById(int theId);
	
	void saveCourseforReview(Course thecourse);
	
	Course findCourseAndReviewsByCourseId(int theId);
	
//	void deleteCourseById(int theId);
}

