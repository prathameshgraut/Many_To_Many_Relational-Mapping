package mapping.com.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mapping.com.Entity.Course;

@Repository
public interface courseRepo extends JpaRepository<Course, Integer> {

}
