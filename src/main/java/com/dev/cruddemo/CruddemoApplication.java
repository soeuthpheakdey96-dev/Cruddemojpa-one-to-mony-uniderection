package com.dev.cruddemo;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.dev.cruddemo.Dao.AppDao;
import com.dev.cruddemo.Entity.Course;
import com.dev.cruddemo.Entity.Instructor;
import com.dev.cruddemo.Entity.InstructorDetail;
import com.dev.cruddemo.Entity.Review;


@SpringBootApplication
public class CruddemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CruddemoApplication.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(AppDao appDao) {
        return runner -> {

//         createInstructorWithCourse(appDao);
//            findInstructorWithCourseById(appDao);
//            deleteInstructorwithcourseById(appDao);
//           findCourseForInstructor(appDao);
//        	findCourseforInstructor(appDao);
//        	updateCourse(appDao);
//        	update(appDao);
//        	deleteCourseById(appDao);
//        	createCourseAndReviews(appDao);
//        	FindCoursAndReviewByCourseId(appDao);
       };
    }
    
    private void createInstructorWithCourse(AppDao appDao) {
    	
    	Instructor teminstructor = new Instructor("susan","Public","susan.public@gmail.com");
    	
    	InstructorDetail teminstructorDetail = new InstructorDetail("htpp://www.youtube.com","Video Game");
    	
    	teminstructor.setInstructorDetail(teminstructorDetail);
    	
    	Course temcourse1 = new Course("Hello world!");
    	
    	Course temcourse2 = new Course("Are you ok?");
    	
    	teminstructor.add(temcourse1);
    	teminstructor.add(temcourse2);
    	
    	System.out.println("Saving Instructor:"+teminstructor);
    	System.out.println("The Course : " + teminstructor.getCourse());
    	
    	appDao.save(teminstructor);
    	
    }
    
    private void findInstructorWithCourseById(AppDao appDao) {
    	
    	int theId = 3;
    	
    	System.out.println("Finding Instructor id: "+theId);
    	
    	Instructor theInstructor = appDao.findInstructorById(theId);
    	
    	System.out.println("The Instructor Id is :" +theInstructor);
    	
    	System.out.println("The Instructor Detail is :"+theInstructor.getInstructorDetail());
    	
    	System.out.println("The course :"+theInstructor.getCourse());
    	
    	System.out.println("Done!!");
    	   	
    }
    
    private void deleteInstructorwithcourseById(AppDao appDao) {
    	
    	int theid = 1;
    	
    	System.out.println("Deleting Instructor id :"+theid);
    	
    	appDao.deleteInstructorbyId(theid);
    	
    	System.out.println("Done!!");
    }
    
//    private void findCourseforInstructor(AppDao appDao) {
//    	
//  int id =13;
//    	
//    	int theid = 3;
//    	
//    	System.out.println("Course id is:"+theid);
//    	
//    	Instructor theinstructor = appDao.findInstructorById(theid);
//    	
//    	Course thecourse = appDao.findCourseById(theid);
//   	
//    	thecourse.setInstructor(theinstructor);
//    	
//    	theinstructor.add(thecourse);
//    	
//    	
//    	System.out.println("The Instructor is :"+theinstructor);
//    	System.out.println("The InstructorDetail is :"+theinstructor.getInstructorDetail());
//    	System.out.println("The courseforInstructor:"+thecourse);
//    	
//    }
    
//    private void findCourseForInstructor(AppDao appDao) {
//
//        
//        int theid = 3;
//        Instructor instructor = appDao.findInstructorById(theid);
//
//        
//        int id = 13;
//        Course course = appDao.findCourseById(id);
//
//        
//        course.setInstructor(instructor);
//
//        
//        System.out.println("The courseforInstructor: " + instructor.getCourse());
//    }
//    
    private void findCourseForInstructor(AppDao appDao) {

        int theid = 3;

        // find instructor
        Instructor instructor =
                appDao.findInstructorById(theid);

        // get courses for instructor
        List<Course> courses = instructor.getCourse();

        instructor.setCourse(courses);
        // print instructor
        System.out.println("Instructor: " + instructor);

        // print courses
        System.out.println("Courses: " + courses);
    }
    
    private void update(AppDao appDao) {
    	
    	int theid = 3;
    	
    	Instructor theinstructor = appDao.findInstructorById(theid);
    	
    	theinstructor.setEmail("Mary@gmail.com");
    	theinstructor.setFirst_name("Mary");
    	theinstructor.setLast_name("Black");
    	
    	appDao.update(theinstructor);
    	System.out.println("Update sucess");
    }
//    void update(Course tempCourse);
  
//    void deleteCourseById(int theId);
    
    private void updateCourse(AppDao appDao) {
    	
    	int id = 14;
    	
    	Course thecourse = appDao.findCourseById(id);
    	
    	thecourse.setTitle("Hello world");
    	
    	appDao.update(thecourse);
    	
    	System.out.println("Updated Sucess");
    	
    }    
//    private void createCourseAndReviews(AppDao appDao) {
//
//    	Instructor teminstructor =
//                new Instructor("susan","Public","susan.public@gmail.com");
//
//        InstructorDetail teminstructorDetail =
//                new InstructorDetail("http://www.youtube.com","Video Game");
//
//        teminstructor.setInstructorDetail(teminstructorDetail);
//
//        // create courses
//        Course temcourse1 = new Course("Hello world!");
//
//        Course temcourse2 = new Course("Are you ok?");
//
//        // add reviews for course 1
//     // add reviews for course 1
//        temcourse1.addReview(new Review("Great course"));
//        temcourse1.addReview(new Review("Awesome"));
//        temcourse1.addReview(new Review("Very helpful"));
//
//        // add reviews for course 2
//        temcourse2.addReview(new Review("Nice explanation"));
//        temcourse2.addReview(new Review("Excellent"));
//        temcourse2.addReview(new Review("Good course"));
//
//        // add courses to instructor
//        teminstructor.add(temcourse1);
//        teminstructor.add(temcourse2);
//
//        System.out.println("Saving Instructor: " + teminstructor);
//
//        System.out.println("The Course : " + teminstructor.getCourse());
//
//        // save instructor
//        appDao.save(teminstructor);
//    
//}
    
    private void createCourseAndReviews(AppDao appDao) {
    	
    	
    	Course thecourse = new Course("Backend Devloper");
    	
    	
    	thecourse.add(new Review("Security"));
    	thecourse.add(new Review("API"));
    	thecourse.add(new Review("JWT"));
    	
    	appDao.saveCourseforReview(thecourse);
    	
    	System.out.println("Saving TheCourse:");
    }   
    
    private void FindCoursAndReviewByCourseId(AppDao appDao) {
    	
    	int theId = 15; 
    	
    	Course theCourse = appDao.findCourseAndReviewsByCourseId(theId);
    	
    	List<Review> review = theCourse.getReview();
    	
    	theCourse.setReview(review);
    	
    	System.out.println("The Course found :"+theCourse);
    	 
     	
    }
    private void deleteCourseById(AppDao appDao) {
    	
    	int theId =15;
    	
    	Course thecourse = appDao.findCourseById(theId);
    	
    	appDao.deleteCourseById(theId);
    	
    	System.out.println("Deleting Course :"+thecourse);
        
}    
}