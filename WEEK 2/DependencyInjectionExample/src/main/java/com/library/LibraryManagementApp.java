package com.library;

import com.library.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LibraryManagementApp {

    public static void main(String[] args) {

        System.out.println("---- Dependency Injection Example ----");

        // Spring loads the XML config and injects dependencies automatically
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Get BookService bean - BookRepository is already injected into it by Spring
        BookService bookService = (BookService) context.getBean("bookService");

        // Test the injected dependency
        bookService.addBook("Design Patterns");
        bookService.addBook("Refactoring");
        bookService.getBook(1);

        ((ClassPathXmlApplicationContext) context).close();

        System.out.println("Dependency Injection verified successfully.");
    }
}