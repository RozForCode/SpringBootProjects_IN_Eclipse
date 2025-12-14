package ca.sheridancollege.johnavro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ca.sheridancollege.johnavro.beans.Student;

@SpringBootApplication
public class Lecture3LombokApplication {

	public static void main(String[] args) {
		SpringApplication.run(Lecture3LombokApplication.class, args);
		Student s = new Student(100,"N","J");
//		s.setId(100);
//		s.setName("Nav");
//		s.setLastName("Johnson");
		System.out.println(s);
	}

}
