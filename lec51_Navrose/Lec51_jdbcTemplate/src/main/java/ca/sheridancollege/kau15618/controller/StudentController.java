package ca.sheridancollege.kau15618.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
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
		model.addAttribute("testStud",new Student());
		return "index";
	}
	@PostMapping("/insertStudent")
	public String insertStudent(Model model, @ModelAttribute Student student) { 
		da.insertStudent(student);
		model.addAttribute("studentList", da.getStudentList());
		model.addAttribute("testStud", new Student());
		return "index";
	}
	@GetMapping("/deleteStudentById/{id}")
	public String deleteStudentById(Model model, @PathVariable Long id) {
		da.deleteStudentById(id);
		model.addAttribute("testStud", new Student());
		model.addAttribute("studentList", da.getStudentList());
		return "index";
		}
	@GetMapping("/editStudentById/{id}")
	public String editStudentById(Model model, @PathVariable Long id, @ModelAttribute Student student) {
		Student testStud = da.getStudentListById(id).get(0);
		model.addAttribute("student", testStud);
		da.insertStudent(student);
		
		
		da.deleteStudentById(id);
		model.addAttribute("testStud", new Student());
		model.addAttribute("studentList", da.getStudentList());
	return "index";
	}

}
/*
 * 
 * for edit update the insert function in DatabaseAccess to check if Student has id
 * if id== null then normal insertion
 * and make query function in database access class to update the database
 * 
 */
