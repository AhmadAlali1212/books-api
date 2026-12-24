package com.example.books.repository;

import com.example.books.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository implements IBookRepository {

    private final List<Book> books = new ArrayList<>();
    private long nextId = 1;

    @Override
    public List<Book> findAll() {
        return List.copyOf(books);
    }

    @Override
    public Book save(Book book) {
        Book saved = new Book(nextId++, book.title(), book.author(),
                book.isbn(), book.publishedYear());
        books.add(saved);
        return saved;
    }

    @Override
    public boolean deleteById(Long id) {
        return books.removeIf(book -> book.id().equals(id));
    }
}