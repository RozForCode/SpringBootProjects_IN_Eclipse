package ca.sheridancollege.johnavro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.johnavro.beans.Student;
import ca.sheridancollege.johnavro.database.DatabaseAccess;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("api/v1/students")
public class StudentController {
	@Autowired
	private DatabaseAccess da;
	
	@GetMapping
	public List<Student> getStudentCollection() {
	return da.findAll();
	}

	@GetMapping(value = "/{id}") // "value" only here to illustrate our Mappings can do more!
	public Student getIndividualStudent(@PathVariable Long id) {
	return da.findById(id);
	}
	@PostMapping(consumes = "application/json")
	public String postStudent(@RequestBody Student student) {
	return "http://localhost:8080/api/v1/students/" + da.save(student);
	}
	@PutMapping(consumes="application/json")
	public String putStudentCollection(@RequestBody List<Student> studentList) {
	da.deleteAll();
	da.saveAll(studentList);
	return "Total Records: " + da.count();
	}
	// put individual
	@PutMapping(consumes="application/json", value = "/{id}")
	public String putStudent(@RequestBody Student student,@PathVariable Long id) {
	
	da.deleteById(id);
//	student.setId(id);
	return "http://localhost:8080/api/v1/students/" + da.save(student);
	}
	// delete individual
	@DeleteMapping(value="/{id}")
	public void deleteStudent(@PathVariable Long id) {
		da.deleteById(id);
	}
	// delete collection
	@DeleteMapping
	public void deleteStudentList() {
		da.deleteAll();
	}

}
