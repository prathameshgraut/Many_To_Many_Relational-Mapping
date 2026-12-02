package mapping.com.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mapping.com.Entity.Course;
import mapping.com.Repo.courseRepo;
import mapping.com.Service.courseService;

@Service
public class courseServiceImpl implements courseService {

	@Autowired
	courseRepo courseRepo;
	
	@Override
	public void addCourse(Course course) {
		
		courseRepo.save(course);
	}

}
