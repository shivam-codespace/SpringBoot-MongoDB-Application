package com.example.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.BookEntity;
import com.example.repo.BookRepo;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
public class BookRestController {

	@Autowired
	private BookRepo bookRepo;
	
	@PostMapping("/book")
	public ResponseEntity<String> addBook(@RequestBody BookEntity bookEntity){
		bookRepo.save(bookEntity);
		return new ResponseEntity<>("Book Saved",HttpStatus.OK);
	}
	
	@GetMapping("/books")
	public List<BookEntity> Books(){
		return bookRepo.findAll();
	}
	
	@GetMapping("/book/{bookId}")
	public BookEntity getBookById(@PathVariable Integer bookId) {
		return bookRepo.findByBookId(bookId);
	}
	
	@DeleteMapping("/book/{id}")
	public String deleteBookById(@PathVariable String id) {
		bookRepo.deleteById(id);
		return "Delete Succesfully";
	}
}
