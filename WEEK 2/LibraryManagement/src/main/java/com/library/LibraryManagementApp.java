package com.library;

import com.library.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LibraryManagementApp {

    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        BookService bookService = (BookService) context.getBean("bookService");

        System.out.println("---- Library Management System ----");
        bookService.addBook("Clean Code");
        bookService.addBook("The Pragmatic Programmer");
        bookService.getBook(1);

        ((ClassPathXmlApplicationContext) context).close();

        System.out.println("Spring context loaded and tested successfully.");
    }
}