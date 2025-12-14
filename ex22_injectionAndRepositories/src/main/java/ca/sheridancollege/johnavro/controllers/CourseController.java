package ca.sheridancollege.johnavro.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.sheridancollege.johnavro.beans.Course;
import ca.sheridancollege.johnavro.repositories.CourseList;

@Controller
public class CourseController {

	private CourseList courseList;
	public CourseController(CourseList courseList) {
		super();
		this.courseList = courseList;
	}

	@GetMapping("/")
	public String index() {
		return "index";
	}
	
	@PostMapping("/formPost")
	public String formPost(@RequestParam int id, @RequestParam String prefix, @RequestParam int code, @RequestParam String name ) {
		Course course = new Course(id,prefix,name,code);
		courseList.getCourseList().add(course);
		System.out.println("***");
		for(Course c:courseList.getCourseList()) {
			System.out.println(c);
		}
		return "page";
	}
	@PostMapping("/emptyList")
	public String emptyList() {
		courseList.emptyList();
		System.out.println("List cleared");
		return "redirect:/";
	}
}
