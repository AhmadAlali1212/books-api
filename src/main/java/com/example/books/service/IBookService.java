package com.example.books.service;

import com.example.books.model.Book;
import java.util.List;

public interface IBookService {
    List<Book> getAllBooks();
    Book addBook(Book book);
    boolean deleteBook(Long id);
}