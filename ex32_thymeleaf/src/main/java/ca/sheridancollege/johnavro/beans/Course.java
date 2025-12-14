package ca.sheridancollege.johnavro.beans;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {
private long id;
private String prefix;
private String code;
private String name;
}
