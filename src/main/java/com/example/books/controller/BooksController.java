package com.example.books.controller;
import java.util.ArrayList; 
import java.util.List; 
 
import org.springframework.web.bind.annotation.DeleteMapping; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.PostMapping; 
import org.springframework.web.bind.annotation.PutMapping; 
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping; 
import org.springframework.web.bind.annotation.RequestParam; 
import org.springframework.web.bind.annotation.RestController; 
 


import com.example.books.entity.Book;
 
@RestController 
@RequestMapping("/api/books") 

public class BooksController {
	private final List<Book> books = new ArrayList<>(); 
	  
	 public BooksController() { 
	  initializeBooks(); 
	 } 
	 private void initializeBooks() { 
	  books.addAll(List.of( 
	    new Book("Title one","Author one","Science"), 
	     
	    new Book("Title two","Author two","Maths"), 
	    new Book("Title three","Author three","History"), 
	    new Book("Title four","Author four","Science"), 
	    new Book("Title five","Author five","Science"), 
	    new Book("Title six","Author six","Science") 
	    )); 
	   
	 } 
	// 1) Getting all books without filtering data or simply return all books 
	// @GetMapping("/api/books") 
	// public List<Book> getBooks() { 
	//   
	//  return books; 
	// } 
	  
	//2) Getting books by using Query parameters and filter data as per requirement 
	  
	 //@GetMapping("/api/books") 
	 @GetMapping() 
	 public List<Book>getBooks(@RequestParam(required=false) String category){ 
	   
	  if(category == null) { 
	  return books; 
	  } 
	//  List <Book> filteredBooks= new ArrayList<>(); 
	//  for(Book book: books) { 
	//   if(book.getCategory().equalsIgnoreCase(category)) { 
//	    filteredBooks.add(book); 
	//   } 
	//  } 
	//  return filteredBooks; 
	   
	 //Same implementation using Stream API/lambda 
	   
	   
	 return books.stream() 
	             .filter(book->book.getCategory().equalsIgnoreCase(category)) 
	        .toList(); 
	 } 
	  
	 //@GetMapping("/api/books/{title}") 
	 @GetMapping("/{title}") 
	 public Book getBookByTitle(@PathVariable String title) { 
	   
	//  for(Book book: books) { 
	//   if(book.getTitle().equalsIgnoreCase(title)) { 
//	    return book; 
	//   } 
	//  } 
	//  return null; 
	//   
	   
	  //Implementation using Lambda 
	   
	  return books.stream() 
	    .filter(book->book.getTitle().equalsIgnoreCase(title)) 
	    .findFirst() 
	    .orElse(null); 
	   
	} 
	  
	//Post request in Spring Boot REST 
	//Adding a new book to your list 
	 //@PostMapping("/api/books") 
	 @PostMapping() 
	 public void createBook(@RequestBody Book newBook) { 
	//  for(Book book : books) { 
	//   if(book.getTitle().equalsIgnoreCase(newBook.getTitle())) { 
//	    return; 
//	     
	//   } 
	//  } 
	//   books.add(newBook); 
	   
	  //same as above: implementation using stream API 
	   
	 boolean isNewBook = books.stream() 
	 .noneMatch(book->book.getTitle().equalsIgnoreCase(newBook.getTitle())); 
	  if(isNewBook) { 
	   books.add(newBook); 
	  } 
	 } 
	 //updating data 
	 //@PutMapping("/api/books/{title}") 
	 @PutMapping("/{title}") 
	 public void updateBook(@PathVariable String title,@RequestBody Book updateBook) 
	{ 
	   
	  for(int i=0; i<books.size();i++){ 
	   if(books.get(i).getTitle().equalsIgnoreCase(title)) { 
	    books.set(i, updateBook); 
	    return; 
	   } 
	    
	  } 
	 } 
	  
	 //deleting data 
	  
	 //@DeleteMapping("/api/books/{title}") 
	 @DeleteMapping("/{title}") 
	 public void deleteBook(@PathVariable String title) { 
	  books.removeIf(book->book.getTitle().equalsIgnoreCase(title)); 
	 } 
	  
	} 
	 



