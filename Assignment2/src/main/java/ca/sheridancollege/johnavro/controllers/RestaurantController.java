package ca.sheridancollege.johnavro.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.johnavro.beans.Restaurant;
import ca.sheridancollege.johnavro.database.DatabaseAccess;

@Controller
public class RestaurantController {
	@Autowired
	private DatabaseAccess da;
	@GetMapping("/")
	public String index(Model model) {
		System.out.println( da.getReviews());
		model.addAttribute("restaurantList", da.getReviews());
		model.addAttribute("restaurant",new Restaurant());
		return "index";
	}
	@PostMapping("/insertRestaurant")
	public String insertRestaurant(Model model, @ModelAttribute Restaurant restaurant) { 
		da.insertReview(restaurant);
		model.addAttribute("restaurantList", da.getReviews());
		model.addAttribute("restaurant", new Restaurant());
		return "index";
	}
}
