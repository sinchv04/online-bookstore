package com.example.Online_Bookstore.repository;
 
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Online_Bookstore.model.Book;
 
public interface BookRepository extends JpaRepository<Book, Long> {
}