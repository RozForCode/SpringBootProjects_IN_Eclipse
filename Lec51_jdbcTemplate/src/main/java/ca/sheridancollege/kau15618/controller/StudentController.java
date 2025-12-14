package ca.sheridancollege.kau15618.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.kau15618.beans.Student;
import ca.sheridancollege.kau15618.database.DatabaseAccess;

@Controller
public class StudentController {
	@Autowired
	private DatabaseAccess da;
	@GetMapping("/")
	public String index(Model model) {
//		da.insertStudentHardCoded();   for hard coded insertion
		model.addAttribute("studentList", da.getStudentList());
		model.addAttribute("student",new Student());
		return "index";
	}
	@PostMapping("/insertStudent")
	public String insertStudent(Model model, @ModelAttribute Student student) { 
		da.insertStudent(student);
		model.addAttribute("studentList", da.getStudentList());
		model.addAttribute("student", new Student());
		return "index";
	}
}
