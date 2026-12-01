package mapping.com.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mapping.com.Entity.Teacher;
import mapping.com.Repo.TeacherRepo;
import mapping.com.Service.TeacherService;

@Service
public class TeacherRepoServiceImpl implements TeacherService {

	
	@Autowired
	TeacherRepo teacherRepo;
	
	@Override
	public void saveTeacher(Teacher teacher) {
		teacherRepo.save(teacher);
	}

}
