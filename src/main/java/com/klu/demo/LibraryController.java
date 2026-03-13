package com.klu.demo;
import com.klu.demo.Book;
	import org.springframework.web.bind.annotation.*;
	import java.util.ArrayList;
	import java.util.Arrays;
	import java.util.List;

	@RestController
	public class LibraryController {

	    private List<Book> bookList = new ArrayList<>();

	    // 2. /welcome
	    @GetMapping("/welcome")
	    public String welcome() {
	        return "Welcome to the Online Library System!";
	    }

	    // 3. /count
	    @GetMapping("/count")
	    public int getBookCount() {
	        return 100;
	    }

	    // 4. /price
	    @GetMapping("/price")
	    public double getBookPrice() {
	        return 499.99;
	    }

	    // 5. /books
	    @GetMapping("/books")
	    public List<String> getBooks() {
	        return Arrays.asList("Java Basics", "Spring Boot Guide", "Microservices");
	    }

	    // 6. /books/{id}
	    @GetMapping("/books/{id}")
	    public String getBookById(@PathVariable int id) {
	        return "Details of book with ID: " + id;
	    }

	    // 7. /search?title=
	    @GetMapping("/search")
	    public String searchBook(@RequestParam String title) {
	        return "Searching for book with title: " + title;
	    }

	    // 8. /author/{name}
	    @GetMapping("/author/{name}")
	    public String getAuthor(@PathVariable String name) {
	        return "Books written by author: " + name;
	    }

	    // 9. /addbook
	    @PostMapping("/addbook")
	    public String addBook(@RequestBody Book book) {
	        bookList.add(book);
	        return "Book added successfully!";
	    }

	    // 10. /viewbooks
	    @GetMapping("/viewbooks")
	    public List<Book> viewBooks() {
	        return bookList;
	    }
	}
