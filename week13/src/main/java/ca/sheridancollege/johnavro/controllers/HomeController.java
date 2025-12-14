package ca.sheridancollege.johnavro.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import ca.sheridancollege.johnavro.email.Email;

@Controller
public class HomeController {

	@Autowired
	private Email email;
	
	@GetMapping("/sendMessage")
	public String sendMessage() {
		email.sendEmail("s07376727@gmail.com", "hIIYA", "HOW YA DOING");
		return "index";
	}
}
