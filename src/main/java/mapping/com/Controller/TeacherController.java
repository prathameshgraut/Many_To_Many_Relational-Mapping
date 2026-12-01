package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import mapping.com.Entity.Teacher;
import mapping.com.Service.TeacherService;

@RestController
public class TeacherController {
	
	@Autowired
	TeacherService teacherService;
	
	@PostMapping("saveTeacher")
	public ResponseEntity<Object> saveTeacher(@RequestBody Teacher teacher){
		teacherService.saveTeacher(teacher);
		return new ResponseEntity<Object>("Teacher Can Be Stored Successfully....",HttpStatus.CREATED);
	}

}
