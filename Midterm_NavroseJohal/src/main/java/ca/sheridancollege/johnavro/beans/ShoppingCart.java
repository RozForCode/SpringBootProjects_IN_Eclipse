package ca.sheridancollege.johnavro.beans;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ShoppingCart {
	private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String url;
    private String store;
    @DateTimeFormat(pattern="yyyy-MM-dd")
	private LocalDate addDate;
}
