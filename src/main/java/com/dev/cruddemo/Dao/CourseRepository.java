package com.dev.cruddemo.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dev.cruddemo.Entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer>{

}
