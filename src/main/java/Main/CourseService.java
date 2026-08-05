package Main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
	@Autowired
	private CourseRepo repo;

	@Autowired
	private CourseRegistryRepo courseregisterrepo;
	
	
	public List<Course> availableCourse() {
		
		return repo.findAll();
	}
	
	public List<CourseRegistry> enrolledStudent()
	{
		return courseregisterrepo.findAll();
	}

	public void enrolledCourse(String name, String emailId, String courseName) {
		CourseRegistry c=new CourseRegistry(name,emailId,courseName);
		courseregisterrepo.save(c);
		
	}

}
