package com.dev.cruddemo.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.dev.cruddemo.Entity.Course;
import com.dev.cruddemo.Entity.Instructor;
import com.dev.cruddemo.Entity.InstructorDetail;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class AppDaomlpl implements AppDao{
	
	private EntityManager entityManager;
	
	@Autowired
	public AppDaomlpl(EntityManager theentity) {
		
	this.entityManager  = theentity;
	}
	@Override
	@Transactional
	public void save(Instructor theinstructor) {
		entityManager.persist(theinstructor);
		
	}
	
	@Override
	public InstructorDetail findInstructorDetailById(int theid) {
		
		return entityManager.find(InstructorDetail.class, theid);
	}
	@Override
	@Transactional
	public void deleteInstructorDetailById(int theId) {
		
		InstructorDetail getInstructorDetailId = entityManager.find(InstructorDetail.class, theId);
			
		entityManager.remove(getInstructorDetailId);
		
	}
	@Override
	@Transactional
	public void deleteInstructorbyId(int theid) {
		
		Instructor theinstructor = entityManager.find(Instructor.class, theid);
		
		 List<Course> courses = theinstructor.getCourse();
		 
		    for (Course tempCourse : courses) {
		        tempCourse.setInstructor(null);
		    }
		
		entityManager.remove(theinstructor);
		
	}
	@Override
	public Instructor findInstructorById(int theId) {
		
		return entityManager.find(Instructor.class, theId);
	}
	@Override
	@Transactional
	public Course findCourseById(int id) {
		
		return entityManager.find(Course.class, id);
	}
	@Override
	@Transactional
	public void update(Instructor theinstructor) {
		
		entityManager.merge(theinstructor);
		
		
	}
	@Override
	@Transactional 
	public void update(Course tempCourse) {
		
		entityManager.merge(tempCourse);
		
	}
    @Override
    @Transactional
    public void deleteCourseById(int id) {
        Course course = entityManager.find(Course.class, id);
//        if (course != null) {
//            // Break relationship with instructor first
//            Instructor instructor = course.getInstructor();
//            if (instructor != null) {
//                instructor.getCourse().remove(course);
//                course.setInstructor(null);
//            }
            entityManager.remove(course);
        }

	@Override
	@Transactional 
	public void saveCourseforReview(Course thecourse) {
		
		entityManager.persist(thecourse);
		
	}
	@Override
	@Transactional
	public Course findCourseAndReviewsByCourseId(int theId) {
		
		return entityManager.find(Course.class, theId);
	}
}
