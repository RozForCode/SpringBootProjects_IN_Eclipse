package ca.sheridancollege.johnavro.beans;

import java.math.BigDecimal;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VideoGames {
	private Long id;
	private String title;
	private String publisher;
	private String platform;
	private final String[] platforms = {"ps5","ps4","xbox"};
	private BigDecimal price;
	
}
