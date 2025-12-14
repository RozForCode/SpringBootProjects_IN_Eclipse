package ca.sheridancollege.johnavro.controllers;



import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import ca.sheridancollege.johnavro.beans.CoffeeProduct;


@Controller
public class HomeController {

final String REST_URL = "http://localhost:8080/api/v1/CoffeeProducts";

@GetMapping("/")
public String index(Model model, RestTemplate restTemplate) {
	
ResponseEntity<CoffeeProduct[]> responseEntity = restTemplate.getForEntity(REST_URL, CoffeeProduct[].class);
model.addAttribute("productList", responseEntity.getBody());
return "index";
}



@GetMapping(value="/getProduct/{id}", produces="application/json")
@ResponseBody
public CoffeeProduct getProduct(@PathVariable int id, RestTemplate restTemplate) {
ResponseEntity<CoffeeProduct> responseEntity = restTemplate.getForEntity
(REST_URL + "/" + id, CoffeeProduct.class);
return responseEntity.getBody();
}



@GetMapping("/crud") 
public String crud(Model model, RestTemplate restTemplate) {

	ResponseEntity<CoffeeProduct[]> responseEntity = restTemplate.getForEntity(REST_URL, CoffeeProduct[].class);
	model.addAttribute("productList", responseEntity.getBody());
	return "/indexCRUD";
}



}
