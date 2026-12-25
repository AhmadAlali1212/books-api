package com.example.books.service;

import com.example.books.model.Book;
import com.example.books.repository.IBookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService implements IBookService {

    private final IBookRepository repository;

    public BookService(IBookRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    @Override
    public Book addBook(Book book) {
        if (book.title() == null || book.title().isBlank()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
        if (book.author() == null || book.author().isBlank()) {
            throw new IllegalArgumentException("Author must not be empty");
        }
        return repository.save(book);
    }

    @Override
    public boolean deleteBook(Long id) {
        return repository.deleteById(id);
    }
}