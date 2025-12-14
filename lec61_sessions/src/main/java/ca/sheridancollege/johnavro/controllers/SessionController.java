package ca.sheridancollege.johnavro.controllers;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.johnavro.beans.SessionStudent;
import jakarta.servlet.http.HttpSession;

@Controller
public class SessionController {
	
	@GetMapping("/test")
	public String test(Model model, HttpSession session) {
		if(session.isNew()) {
			session.setAttribute("myTest","New Session");
		}else {
			
			session.setAttribute("myTest", "Welcome Back");
		}
		session.setAttribute("sessionId", session.getId());
		return "test";
	}
	@GetMapping("/")
	public String index(Model model) {
		model.addAttribute("sessionStudent", new SessionStudent());
		return "index";
	}
	@PostMapping("/insertSession")
	public String insertSession(HttpSession session, Model model, @ModelAttribute SessionStudent sessionStudent) {
		List<SessionStudent> studentList;
		if(session.isNew()) {
			studentList = new CopyOnWriteArrayList<SessionStudent>();
			
		}else 
			studentList=(CopyOnWriteArrayList<SessionStudent>)session.getAttribute("studentList");
			
		studentList.add(sessionStudent);
			session.setAttribute("studentList", studentList);
			model.addAttribute("sessionStudent", new SessionStudent());
		
		return "index";
	}

}
