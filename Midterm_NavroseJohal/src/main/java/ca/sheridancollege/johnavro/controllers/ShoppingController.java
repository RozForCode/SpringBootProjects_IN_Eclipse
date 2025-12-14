package ca.sheridancollege.johnavro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.johnavro.beans.ShoppingCart;
import ca.sheridancollege.johnavro.database.DatabaseAccess;

@Controller
public class ShoppingController {
	@Autowired
	private DatabaseAccess da;
	@GetMapping("/")
	public String index(Model model) {
		ShoppingCart ShoppingCart = new ShoppingCart();
		List<ShoppingCart> ShoppingCartList = da.getShoppingCartList();
		model.addAttribute("ShoppingCart", ShoppingCart);
		model.addAttribute("ShoppingCartList", ShoppingCartList);
		return "index";
	}
	@PostMapping("/insertShoppingCart")
	public String insertShoppingCart(Model model,@ModelAttribute ShoppingCart ShoppingCart) {
		if(ShoppingCart.getId() == null) {
			da.insertShoppingCart(ShoppingCart);
		}else {
			da.updateShoppingCart(ShoppingCart);
		}
		model.addAttribute("ShoppingCart", new ShoppingCart());
		model.addAttribute("ShoppingCartList", da.getShoppingCartList());
		return "index";
	}
	@GetMapping("/deleteShoppingCart/{id}")
	public String deleteShoppingCart(Model model, @PathVariable Long id) {
		da.deleteShoppingCart(id);
		model.addAttribute("ShoppingCart",new ShoppingCart());
		model.addAttribute("ShoppingCartList",da.getShoppingCartList());
		
		return "index";
	}
	@GetMapping("/updateShoppingCart/{id}")
	public String editAppiontment(Model model, @PathVariable Long id) {
		ShoppingCart currentShoppingCart = da.getShoppingCartById(id).get(0);
		model.addAttribute("ShoppingCart", currentShoppingCart);
		
		model.addAttribute("ShoppingCartList", da.getShoppingCartList());
		return "index";
	}
}
