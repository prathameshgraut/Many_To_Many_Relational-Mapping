package mapping.com.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mapping.com.Controller.StudentController;
import mapping.com.Entity.Student;
import mapping.com.Entity.Teacher;
import mapping.com.Repo.StudentRepo;
import mapping.com.Repo.TeacherRepo;
import mapping.com.Service.SchoolService;


@Service
public class SchoolServiceImpl implements SchoolService{

	@Autowired
	TeacherRepo teacherRepo;
	
	@Autowired
	StudentRepo studentRepo;

	
	@Override
	public void saveSchool(int tId, int sId) {
		
		Teacher teacher= teacherRepo.findById(tId).get();
		Student student= studentRepo.findById(sId).get();
		
		List<Student> listOfStudent =  teacher.getStudent();
		      listOfStudent.add(student);
		      teacherRepo.save(teacher);
		
	}


	@Override
	public List<Object[]> getAllRecord() {
		List<Object[]> Fkrecord= teacherRepo.getAlltId_sId();
		return Fkrecord;
	}
	

}
