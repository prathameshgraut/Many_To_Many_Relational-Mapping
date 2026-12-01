package mapping.com.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mapping.com.Entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

}
