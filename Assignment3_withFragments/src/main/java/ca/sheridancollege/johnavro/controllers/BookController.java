package ca.sheridancollege.johnavro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.johnavro.beans.Book;
import ca.sheridancollege.johnavro.database.DatabaseAccess;
import lombok.NoArgsConstructor;

@RestController
@RequestMapping("/api/v1/Books")
@NoArgsConstructor
public class BookController {

	
	@Autowired
	@Lazy
	private DatabaseAccess da;
	@GetMapping
	public List<Book> getBookCollection() {
	return da.findAll();
	}
	
	@GetMapping(value = "/{id}") 
	public Book getIndividualBook(@PathVariable Long id) {
	return da.findById(id);
	}
	@PostMapping(consumes = "application/json")
	public String postBook(@RequestBody Book Book) {
	return "Total Records: " + da.count() + " Book Id created - " + da.save(Book) ;
	}
	@PutMapping(consumes="application/json")
	public String putBookCollection(@RequestBody List<Book> BookList) {
	da.deleteAll();
	da.saveAll(BookList);
	return "Total Records: " + da.count();
	}
	// put individual
	@PutMapping(consumes="application/json", value = "/{id}")
	public String putBook(@RequestBody Book Book,@PathVariable Long id) {
	
	return "Book Id updated - " + da.update(Book);
	}
	// delete individual
	@DeleteMapping(value="/{id}")
	public void deleteBook(@PathVariable Long id) {
		da.deleteById(id);
	}
	// delete collection
	@DeleteMapping
	public void deleteBookList() {
		da.deleteAll();
	}


}
