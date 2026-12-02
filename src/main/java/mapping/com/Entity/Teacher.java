package mapping.com.Entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class Teacher {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String subject;
	@ManyToMany
	@JoinTable(
	    name = "Teacher_Student",
	    joinColumns = @JoinColumn(name = "Teacher_Id"),
	    inverseJoinColumns = @JoinColumn(name = "Student_Id")
	)
	private List<Student> student;


	@ManyToMany
	@JoinTable(
	    name = "Teacher_Course",
	    joinColumns = @JoinColumn(name = "Teacher_Id"),
	    inverseJoinColumns = @JoinColumn(name = "Course_Id")
	)
	private List<Course> courses;
	
	
	
	public List<Course> getCourses() {
		return courses;
	}
	public void setCourses(List<Course> courses) {
		this.courses = courses;
	}
	public List<Student> getStudent() {
		return student;
	}
	public void setStudent(List<Student> student) {
		this.student = student;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
}