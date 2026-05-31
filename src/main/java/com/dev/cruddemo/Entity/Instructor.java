package com.dev.cruddemo.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="instructor")
public class Instructor {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	private String first_name;
	private String last_name;
	private String email;
	
	
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="instructor_detail_id")
	private InstructorDetail instructorDetail;
	
	@OneToMany(mappedBy="instructor",fetch = FetchType.EAGER,
			cascade = {CascadeType.PERSIST, CascadeType.MERGE,
					CascadeType.DETACH, CascadeType.REFRESH})
	private List<Course>course;
	
	public Instructor()  {
		
	}

	public Instructor(String first_name, String last_name, String email) {
		super();
		this.first_name = first_name;
		this.last_name = last_name;
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirst_name() {
		return first_name;
	}

	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}

	public String getLast_name() {
		return last_name;
	}

	public void setLast_name(String last_name) {
		this.last_name = last_name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public InstructorDetail getInstructorDetail() {
		return instructorDetail;
	}

	public void setInstructorDetail(InstructorDetail instructorDetail) {
		this.instructorDetail = instructorDetail;
	}

	public List<Course> getCourse() {
		return course;
	}

	public void setCourse(List<Course> course) {
	    this.course = course;
	}
//	// Instructor.java
	@Override
	public String toString() {
	    return "Instructor{" +
	            "id=" + id +
	            ", firstName='" + first_name + '\'' +
	            ", lastName='" + last_name + '\'' +
	            ", email='" + email + '\'' +
	            ", instructorDetail=" + instructorDetail +
	            '}';
	}
	

	public void add(Course tempCourse) {

        if (course == null) {
            course = new ArrayList<>();
        }

        course.add(tempCourse);

        tempCourse.setInstructor(this);
    }
//
//	@Override
//	public String toString() {
//		return "Instructor [id=" + id + ", first_name=" + first_name + ", last_name=" + last_name + ", email=" + email
//				+ ", instructorDetail=" + instructorDetail + ", course=" + course + ", getId()=" + getId()
//				+ ", getFirst_name()=" + getFirst_name() + ", getLast_name()=" + getLast_name() + ", getEmail()="
//				+ getEmail() + ", getInstructorDetail()=" + getInstructorDetail() + ", getCourse()=" + getCourse()
//				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
//				+ "]";
//	}

//	@Override
//	public String toString() {
//	    return "Instructor{" +
//	            "id=" + id +
//	            ", first_name='" + first_name + '\'' +
//	            ", last_name='" + last_name + '\'' +
//	            ", email='" + email + '\'' +
//	            ", instructorDetail=" + 
//	                (instructorDetail != null 
//	                    ? instructorDetail.getId() 
//	                    : null) +
//	            ", courses=" + 
//	                (course != null ? course.stream()
//	                        .map(Course::getTitle)
//	                        .toList() : null) +
//	            '}';
//	}


//	@Override
//	public String toString() {
//	    return "Instructor{" +
//	            "id=" + id +
//	            ", first_name='" + first_name + '\'' +
//	            ", last_name='" + last_name + '\'' +
//	            ", email='" + email + '\'' +
//	            ", instructorDetailId=" + (instructorDetail != null ? instructorDetail.getId() : null) +
//	            ", coursesCount=" + (course != null ? course.size() : 0) +
//	            '}';
//	}


	
}
