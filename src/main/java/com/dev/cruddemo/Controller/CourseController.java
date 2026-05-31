package com.dev.cruddemo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dev.cruddemo.Entity.Course;
import com.dev.cruddemo.Service.CourseService;

import tools.jackson.databind.json.JsonMapper;

@RestController
@RequestMapping("/api/course")
public class CourseController {

	private CourseService courseService;
	private JsonMapper jsonMapper;
	 
	public CourseController(CourseService courseService,JsonMapper jsonMapper) {
		
		this.courseService = courseService;
		this.jsonMapper = jsonMapper;
	}
	
//	@PostMapping("/course")
//	public Course save(@RequestBody Course thecourse) {
//		
//		Course temcourse = courseService.save(thecourse);
//		
//		return temcourse;
//		
//	}
//
//	@GetMapping("/course/{id}")
//	public Course findCourseById(@PathVariable int id) {
//		
//		
//		return courseService.findCourseById(id);
//		
//		
//		
//	} 
}
