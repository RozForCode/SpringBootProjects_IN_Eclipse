package ca.sheridancollege.johnavro.database;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import ca.sheridancollege.johnavro.beans.CoffeeProduct;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class DatabaseAccessTest {
	@Autowired
	private DatabaseAccess da;
	// test for  deleteProduct, findById,findAll
	@Test // findAll and addProduct
	public void whenInsertProductGetProductList() {
		int initialSize = da.findAll().size();
		CoffeeProduct coffeeProduct = new CoffeeProduct();
		coffeeProduct.setName("test1");
		da.addProduct(coffeeProduct);
		assertEquals(da.findAll().size(),++initialSize, "List should be equals if insert was successful");
	}
	@Test // findbyId and updateProduct
	public void whenUpdateProduct() {
		Long id = (long) 17;
		CoffeeProduct coffeeProduct = da.findById(id);
		coffeeProduct.setName("Navro");
		da.updateProduct(coffeeProduct);
		CoffeeProduct updatedAppointment = da.findById(id);
		assertEquals("Navro",updatedAppointment.getName(),"Name should be the same");
	}

	@Test
	public void whenDeleteAppointment() {
		int initialSize = da.findAll().size();
		CoffeeProduct coffeeProduct = da.findAll().get(0);
		Long id = coffeeProduct.getId();
		da.deleteProduct(id);
		assertEquals(da.findAll().size(),--initialSize, "List length should be one less");
		
	}
}
