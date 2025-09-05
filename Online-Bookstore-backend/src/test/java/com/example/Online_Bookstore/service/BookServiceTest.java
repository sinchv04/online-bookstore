package com.example.Online_Bookstore.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.example.Online_Bookstore.repository.BookRepository;
import com.example.Online_Bookstore.model.Book;

class BookServiceTest {

    @Test
    void getTitle_returnsTitle_whenBookExists() {
        // Arrange
        BookRepository mockRepo = mock(BookRepository.class);
        Optional<Book> bookOpt = Optional.of(new Book(1L, "title", "author", 10.0, "description"));
        when(mockRepo.findById(1L)).thenReturn(bookOpt);

        BookService bookService = new BookService(mockRepo);

        // Act
        String title = bookService.getTitle(1L);

        // Assert
        assertEquals("title", title);
        verify(mockRepo).findById(1L);
        verifyNoMoreInteractions(mockRepo);
    }

    @Test
    void getTitle_returnsUnknown_whenBookMissing() {
        // Arrange
        BookRepository mockRepo = mock(BookRepository.class);
        when(mockRepo.findById(2L)).thenReturn(Optional.empty());

        BookService bookService = new BookService(mockRepo);

        // Act
        String title = bookService.getTitle(2L);

        // Assert
        assertEquals("Unknown", title);
        verify(mockRepo).findById(2L);
        verifyNoMoreInteractions(mockRepo);
    }
}
