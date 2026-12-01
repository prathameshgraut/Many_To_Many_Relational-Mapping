package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import mapping.com.Entity.Student;
import mapping.com.Service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	StudentService studentService;
	
	@PostMapping("saveStudent")
	public ResponseEntity<Object> saveStudent(@RequestBody Student student){
		studentService.saveStudent(student);
		return new ResponseEntity<Object>("Student Record Added Successfully....",HttpStatus.CREATED);
	}

}
