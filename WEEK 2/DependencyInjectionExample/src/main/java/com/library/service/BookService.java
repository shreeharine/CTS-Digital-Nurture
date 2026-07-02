package com.library.service;

import com.library.repository.BookRepository;

public class BookService {

    // Dependency injected by Spring via setter method
    private BookRepository bookRepository;

    // Setter method - Spring calls this to inject BookRepository
    public void setBookRepository(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("BookService: BookRepository injected successfully.");
    }

    public void addBook(String bookTitle) {
        System.out.println("BookService: Adding book - " + bookTitle);
        bookRepository.save(bookTitle);
    }

    public void getBook(int id) {
        System.out.println("BookService: Fetching book with id - " + id);
        String book = bookRepository.findById(id);
        System.out.println("BookService: Found - " + book);
    }
}