package mapping.com.Service;

import java.util.List;

import mapping.com.Entity.Course;

public interface courseService {

	
	void addCourse(Course course);
	
	List<Course> getAllCourse();
	
	Course getCourseById(int id);
	
}
