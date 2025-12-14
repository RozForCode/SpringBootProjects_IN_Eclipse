package ca.sheridancollege.johnavro.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.johnavro.beans.Student;
import ca.sheridancollege.johnavro.database.DatabaseAccess;

@Controller
public class StudentController {
		@Autowired
		private DatabaseAccess da;
		final boolean ADMIN = false;
		
		@GetMapping("/")
		public String index(Model model) {
			model.addAttribute("student", new Student());
			model.addAttribute("studentList", da.getStudentList());
			model.addAttribute("admin",ADMIN);
			return "index";
		}
		
		@PostMapping("/insertStudent")
		public String insertStudent(Model model, @ModelAttribute Student student){
		da.insertStudent(student);
		model.addAttribute("student", new Student());
		model.addAttribute("studentList", da.getStudentList());
		model.addAttribute("admin",ADMIN);
			return "index";
		}
}
