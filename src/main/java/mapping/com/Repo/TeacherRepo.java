package mapping.com.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import mapping.com.Entity.Teacher;

@Repository
public interface TeacherRepo extends JpaRepository<Teacher, Integer>{
	
	@Query(value = "SELECT * FROM Teacher_Student",nativeQuery = true)
	List<Object[]> getAlltId_sId();
	
	
	@Query(value = "SELECT * FROM Teacher_Course",nativeQuery = true)
	List<Object[]> getAlltId_c_id();
}
