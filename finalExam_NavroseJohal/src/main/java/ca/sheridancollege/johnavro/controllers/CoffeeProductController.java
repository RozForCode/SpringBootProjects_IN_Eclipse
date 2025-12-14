package ca.sheridancollege.johnavro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.johnavro.beans.CoffeeProduct;
import ca.sheridancollege.johnavro.database.DatabaseAccess;
import lombok.NoArgsConstructor;

@RestController
@RequestMapping("/api/v1/CoffeeProducts")
@NoArgsConstructor
public class CoffeeProductController {
	@Autowired
	@Lazy
	private DatabaseAccess da;
	
	@GetMapping
	public List<CoffeeProduct> getProductCollection(){
		return da.findAll();
	}
	@GetMapping(value = "/{id}") 
	public CoffeeProduct getIndividualBook(@PathVariable Long id) {
	return da.findById(id);
	}
	
	@PostMapping(consumes = "application/json")
	public String postBook(@RequestBody CoffeeProduct coffeeProduct) {
	return " Book Id created - " + da.addProduct(coffeeProduct) ;
	}
	@PutMapping(consumes="application/json", value = "/{id}")
	public String putBook(@RequestBody CoffeeProduct coffeeProduct,@PathVariable Long id) {
	coffeeProduct.setId(id);
	return "Book Id updated - " + da.updateProduct(coffeeProduct);
	}
	
	@DeleteMapping(value="/{id}")
	public Long deleteBook(@PathVariable Long id) {
		return da.deleteProduct(id);
	}
	
}
