package ca.sheridancollege.johnavro.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;


import ca.sheridancollege.johnavro.beans.Book;

@Controller
public class HomeController {
	
final String REST_URL = "http://localhost:8080/api/v1/Books";

	
	@GetMapping("/")
	public String index(Model model, RestTemplate restTemplate,Authentication authentication) {
		List<String> roleList = new ArrayList<String>();
		for (GrantedAuthority ga: authentication.getAuthorities()) {
		roleList.add(ga.getAuthority());
		}
		model.addAttribute("roleList", roleList);
	ResponseEntity<Book[]> responseEntity = restTemplate.getForEntity(REST_URL, Book[].class);
	model.addAttribute("bookList", responseEntity.getBody());
	return "index";
	}
	
	// security start
	@GetMapping("/secure") 
	public String secureIndex(Model model, Authentication authentication,RestTemplate restTemplate) {
		String email = authentication.getName();
		List<String> roleList = new ArrayList<String>();
		for (GrantedAuthority ga: authentication.getAuthorities()) {
		roleList.add(ga.getAuthority());
		}
		model.addAttribute("email", email);
		model.addAttribute("roleList", roleList);

		ResponseEntity<Book[]> responseEntity = restTemplate.getForEntity(REST_URL, Book[].class);
		model.addAttribute("bookList", responseEntity.getBody());
		return "/secure/indexCRUD";
	}
	
	@GetMapping("/login")
	public String login() {
	return "login";
	}
	@GetMapping("/permission-denied")
	@PostMapping("/permission-denied")
	public String permissionDenied() {
	return "/error/permission-denied";
	}
	
//	securityEnd

	@GetMapping(value="/getBook/{id}", produces="application/json")
	@ResponseBody
	public Book getBook(@PathVariable int id, RestTemplate restTemplate) {
	ResponseEntity<Book> responseEntity = restTemplate.getForEntity
	(REST_URL + "/" + id, Book.class);
	return responseEntity.getBody();
	}
	

}
