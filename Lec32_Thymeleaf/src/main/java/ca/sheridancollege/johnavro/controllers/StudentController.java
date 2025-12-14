package ca.sheridancollege.johnavro.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ca.sheridancollege.johnavro.beans.Student;

@Controller	
public class StudentController {

	List<Student> studentList = new CopyOnWriteArrayList<Student>();
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("serverDate", LocalDate.now());
		return "index";
	}
	@GetMapping("/getStudent")
	public String getStudent(Model model) {
		Student student = new Student(Long.valueOf(234),"Jill");
		model.addAttribute("student",student);
		return "getStudent";
    }
	@GetMapping("/getStudentList")
	public String getStudentList(Model model) {
		studentList.add(new Student(Long.valueOf(12),"Prank"));
		studentList.add(new Student(Long.valueOf(13),"joe"));
		studentList.add(new Student(Long.valueOf(14),"bob"));
		studentList.add(new Student(Long.valueOf(15),"robert"));
		
		model.addAttribute("studentList",studentList);
		return "getStudentList";
	}
}