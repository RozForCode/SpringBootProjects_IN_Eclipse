package ca.sheridancollege.johnavro.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.sheridancollege.johnavro.database.DatabaseAccess;


@Controller
public class HomeController {

	@Autowired
	@Lazy
	private DatabaseAccess da;
	@GetMapping("/")
	public String index() {
	return "index";
	}
	@GetMapping("/secure") 
	public String secureIndex(Model model, Authentication authentication) {
		String email = authentication.getName();
		List<String> roleList = new ArrayList<String>();
		for (GrantedAuthority ga: authentication.getAuthorities()) {
		roleList.add(ga.getAuthority());
		}
		model.addAttribute("email", email);
		model.addAttribute("roleList", roleList);

		return "/secure/index";
	}
	@GetMapping("/secure/check") 
	public String checkIndex() {
	return "/secure/check";
	}
	
	
	@GetMapping("/login")
	public String login() {
	return "login";
	}
	@GetMapping("/permission-denied")
	public String permissionDenied() {
	return "/error/permission-denied";
	}
	@GetMapping("/register")
	public String getRegister () {
		return "register";
	}
	@PostMapping("/register")
	public String postRegister(@RequestParam String username, @RequestParam String password) {
		da.addUser(username, password);
		Long userId = da.findUserAccount(username).getUserId();
		// this next line is dangerous! For extra credit, try making a DatabaseAccess method to find a roleId
//		associate with a role of “ROLE_USER” and add the “correct” id every time 
		da.addRole(userId, Long.valueOf(1));

		return "redirect:/";
	}


}
