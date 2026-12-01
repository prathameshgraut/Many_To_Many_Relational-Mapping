package mapping.com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import mapping.com.Service.SchoolService;

@RestController
public class SchoolController {
	
	@Autowired
	SchoolService schoolService;
	
	@GetMapping("addSchool/{tId}/{sId}")
	public ResponseEntity<Object> addSchool(@PathVariable int tId, @PathVariable int sId){
		schoolService.saveSchool(tId, sId);
		return new ResponseEntity<Object>("Saved School t_Id With s_Id",HttpStatus.ACCEPTED);
	}
	
	
	@GetMapping("getAll")
	ResponseEntity<Object> getAll(){
		return new ResponseEntity<Object>(schoolService.getAllRecord(),HttpStatus.OK);
	}

}
