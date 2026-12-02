package mapping.com.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mapping.com.Entity.Course;
import mapping.com.Repo.courseRepo;
import mapping.com.Service.courseService;
import mapping.com.cache.courseCache;

@Service
public class courseServiceImpl implements courseService {

	@Autowired
	courseRepo courseRepo;
	
	@Autowired
	courseCache courseCache;
	
	@Override
	public void addCourse(Course course) {
		courseRepo.save(course);
	}

	
	//All Record Retrive in DataBase
	@Override
	public List<Course> getAllCourse() {
		return courseCache.getAllCourse();
	}


	@Override
	public Course getCourseById(int id) {
		if(courseCache.checkCourse(id)) {
			return courseCache.getCourseById(id);
		}
		Course c = courseRepo.findById(id).get();
		courseCache.storeNewInsertedCourse(c);
		return c;
	}

}
