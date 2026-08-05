package Main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="http://127.0.0.1:5500/")
public class CourseController {
	
	 @Autowired
	 CourseService service;

	    @GetMapping("/course")
	    public List<Course> availableCourse() {
	        return service.availableCourse();
	    }
	    
	    
	    @GetMapping("/course/enrolled")
	    public List<CourseRegistry> enrolledStudent()
	    {
	    	return service.enrolledStudent();
	    }
	    
	    @PostMapping("/course/register")
	    public String enrolleCourse(@RequestParam("name") String name,
	    		@RequestParam("emailId") String emailId,@RequestParam("courseName") String courseName )
	    {
	    	service.enrolledCourse(name,emailId,courseName);
	    	return "Congralation "+name+" Enrolled the "+" CourseName :"+courseName;
	    }

}
