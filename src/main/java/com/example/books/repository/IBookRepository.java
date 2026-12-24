package com.example.books.repository;

import com.example.books.model.Book;
import java.util.List;

public interface IBookRepository {
    List<Book> findAll();
    Book save(Book book);
    boolean deleteById(Long id);
}