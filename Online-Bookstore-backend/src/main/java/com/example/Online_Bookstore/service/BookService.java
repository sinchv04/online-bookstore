package com.example.Online_Bookstore.service;
 
import org.springframework.stereotype.Service;

import com.example.Online_Bookstore.model.Book;
import com.example.Online_Bookstore.repository.BookRepository;

import java.util.List;
import java.util.Optional;
 
@Service
public class BookService {
 
    private final BookRepository repo;
 
    public BookService(BookRepository repo) {
        this.repo = repo;
    }
 
    public List<Book> getAllBooks() {
        return repo.findAll();
    }
 
    public Book getBookById(Long id) {
        return repo.findById(id).orElse(null);
    }
    
    public String getTitle(Long id) {
        return repo.findById(id)
                .map(Book::getTitle)
                .orElse("Unknown");  // or "Unknown" if that’s what your test expects
    }


 
    public Book addBook(Book book) {
        return repo.save(book);
    }
 
    public Book updateBook(Long id, Book bookDetails) {
        return repo.findById(id).map(book -> {
            book.setTitle(bookDetails.getTitle());
            book.setAuthor(bookDetails.getAuthor());
            book.setPrice(bookDetails.getPrice());
            book.setDescription(bookDetails.getDescription());
            return repo.save(book);
        }).orElse(null);
    }
 
    public void deleteBook(Long id) {
        repo.deleteById(id);
    }
}
 