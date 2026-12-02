package mapping.com.cache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import mapping.com.Entity.Course;
import mapping.com.Repo.courseRepo;

@Component
public class courseCache {

	@Autowired
	courseRepo courseRepo;
	
	Map<Integer, Course> courseList= new HashMap();

   
	//Use Annotation To Call When ever start application....
	@PostConstruct
	public void loadAllCourse() {
		List<Course> cList = courseRepo.findAll();
		for(Course c : cList) {
			courseList.put(c.getId(), c);
		}
	}
	
	
	//If they are added new Record then Stored in Cache
	public void storeNewInsertedCourse(Course course) {
		courseList.put(course.getId(), course);
	}
	
	
	//If they are avilable Record then will be Return
	public Course getCourseById(int id) {
		return courseList.get(id);
	}
	
	
	//get all redcord in cache to server
	public List<Course> getAllCourse(){
		return new ArrayList ( courseList.values());
	}
	
	//if they check existing record in cache
	public boolean checkCourse(int id) {
		return courseList.containsKey(id);
	}
	
}
