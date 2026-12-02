package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import mapping.com.Entity.Course;
import mapping.com.Service.courseService;

@RestController
public class courseController {
	
	@Autowired
	courseService service;
	
	
	@PostMapping("addCourse")
	ResponseEntity<Object> addCourse(@RequestBody Course course){
		service.addCourse(course);
		return new ResponseEntity<Object>("Stored New Course Record....",HttpStatus.CREATED);
		
	}

}
