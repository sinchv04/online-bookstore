package com.example.Online_Bookstore.controller;
 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Online_Bookstore.model.Book;
import com.example.Online_Bookstore.service.BookService;

import java.util.List;
 
@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
public class BookController {
 
    private final BookService service;
 
    public BookController(BookService service) {
        this.service = service;
    }
 
    // ✅ Test endpoint
    @GetMapping("/test")
    public String testApi() {
        return "Book API is working!";
    }
 
    // ✅ Get all books
    @GetMapping
    public List<Book> getBooks() {
        return service.getAllBooks();
    }
 
    // ✅ Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = service.getBookById(id);
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }
 
    // ✅ Create a new book
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return service.addBook(book);
    }
 
    // ✅ Update book by ID
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        Book updated = service.updateBook(id, bookDetails);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }
 
    // ✅ Delete book by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
 