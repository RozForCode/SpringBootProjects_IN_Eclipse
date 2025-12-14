package ca.sheridancollege.johnavro.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import ca.sheridancollege.johnavro.beans.CoffeeProduct;

@SpringBootTest
@AutoConfigureMockMvc
public class CoffeeProductControllerTest {
	
	@Autowired
	private MockMvc mockMvc;
	
	@Test
	public void testGetgetProductCollection() throws Exception {
		this.mockMvc.perform(get("/api/v1/CoffeeProducts"))
		.andExpect(status().isOk());
	}
	@Test
	public void testGetgetProductbyId() throws Exception {
		Long id = 12L;
		this.mockMvc.perform(get("/api/v1/CoffeeProducts/"+id))
		.andExpect(status().isOk());
	}
	@Test
	public void testGetDeletebyId() throws Exception {
		Long id = 13L;
		this.mockMvc.perform(delete("/api/v1/CoffeeProducts/"+id))
		.andExpect(status().isOk());
	}
//	@Test
//	public void testGetPutbyId() throws Exception {
//	    Long id = 14L;
//	    CoffeeProduct product = new CoffeeProduct();
//	    product.setName("Updated Name");
//	    product.setDescription("Updated Description");
//	    product.setPrice(55);
//	    product.setId(id); // ensure this is set if your update method uses it
//
//	    ObjectMapper objectMapper = new ObjectMapper();
//	    String json = objectMapper.writeValueAsString(product);
//
//	    this.mockMvc.perform(put("/api/v1/CoffeeProducts/" + id)
//	            .contentType(MediaType.APPLICATION_JSON)
//	            .content(json))
//	            .andExpect(status().isOk());
//	}
	@Test
	public void testGetPutbyId() throws Exception {
		Long id = 14L;
		this.mockMvc.perform(put("/api/v1/CoffeeProducts/"+id).flashAttr("coffeeProduct", new CoffeeProduct()))
		.andExpect(status().isOk());
	}
	@Test
	public void testGetPost() throws Exception {
		this.mockMvc.perform(post("/api/v1/CoffeeProducts").flashAttr("coffeeProduct", new CoffeeProduct()))
		.andExpect(status().isOk());
	}
	
	
}
