package ca.sheridancollege.johnavro.beans;

import org.junit.jupiter.api.Test;
import static  org.junit.jupiter.api.Assertions.assertEquals;

import ca.sheridancollege.johnavro.beans.Student;

public class StudentTest {
private Long id=34L;
private String name="Nav";
private String lastName="Johnson";

@Test
public void buildStudent() {
	Student test = Student.builder().id(34L).name("Nav").lastName("john").build();
	assertEquals(test.getId(),Long.valueOf(34));
	assertEquals(test.getName(),"Nav");
	assertEquals(test.getLastName(),"john");
}
}
