package ca.sheridancollege.johnavro.beans;

import org.springframework.lang.NonNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
// NoArgs, AllArgs, RequriedArgs - all except those without non-null keyword
@Builder 
public class Student {
	@NonNull
	private  long id;
	private String name;
	private String lastName;
}
