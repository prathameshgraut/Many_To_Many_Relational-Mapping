package mapping.com.Service.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mapping.com.Controller.StudentController;
import mapping.com.Entity.Course;
import mapping.com.Entity.Student;
import mapping.com.Entity.Teacher;
import mapping.com.Repo.StudentRepo;
import mapping.com.Repo.TeacherRepo;
import mapping.com.Repo.courseRepo;
import mapping.com.Service.SchoolService;


@Service
public class SchoolServiceImpl implements SchoolService{

	@Autowired
	TeacherRepo teacherRepo;
	
	@Autowired
	StudentRepo studentRepo;
	
	@Autowired
	courseRepo courseRepo;

	
	@Override
	public void saveSchool(int tId, int sId , int cId) {
		
		Teacher teacher= teacherRepo.findById(tId).get();
		Student student= studentRepo.findById(sId).get();
		Course course= courseRepo.findById(cId).get();
		
		List<Student> listOfStudent =  teacher.getStudent();
		listOfStudent.add(student);
		teacherRepo.save(teacher);
		      
		List<Course> listOfCourse=  teacher.getCourses();
		listOfCourse.add(course);
		teacherRepo.save(teacher);
		
	}


	@Override
	public List<Object[]> getAllRecord() {
		List<Object[]> Fkrecord= teacherRepo.getAlltId_sId();
		return Fkrecord;
	}


	@Override
	public List<Object[]> getAllt_idc_id() {
	 	List<Object[]> FkT_idC_id= teacherRepo.getAlltId_c_id();
		return FkT_idC_id;
	}
	

}
