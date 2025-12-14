package ca.sheridancollege.johnavro.beans;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Songs {

	private Long id;
	private String title;
	private String artist;
	private String genre;
	
	private final String[] Genres = {"Spoken word","Electronic","Rap","Jazz","India","Pop","Coutnry","Classical"};
	
	}

