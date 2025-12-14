package ca.sheridancollege.johnavro.beans;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CoffeeProduct {

	private Long id;
	private String name;
	private String description;
	private int price;
}
