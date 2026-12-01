package mapping.com.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mapping.com.Entity.Student;
import mapping.com.Repo.StudentRepo;
import mapping.com.Service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	
	
	@Autowired
	StudentRepo studentRepo;
	

	@Override
	public void saveStudent(Student student) {
		studentRepo.save(student);
		
	}

}
