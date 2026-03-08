package com.library.service;

import com.library.model.Book;
import com.library.repository.LibraryRepository;
import com.library.strategy.SearchStrategy;

import java.util.List;

/**
 * Service for managing books.
 */
public class BookService {
    private final LibraryRepository repository;

    public BookService(LibraryRepository repository) {
        this.repository = repository;
    }

    public void addBook(Book book) {
        repository.addBook(book);
    }

    public void removeBook(String isbn) {
        repository.removeBook(isbn);
    }

    public void updateBook(Book book) {
        repository.addBook(book); // Updates existing if same ISBN
    }

    public Book getBookByIsbn(String isbn) {
        return repository.getBook(isbn);
    }

    public List<Book> searchBooks(SearchStrategy strategy, String query) {
        return strategy.search(repository.getAllBooks(), query);
    }
}
