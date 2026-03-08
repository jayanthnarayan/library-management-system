package com.library.strategy;

import com.library.model.Book;

import java.util.Collection;
import java.util.List;

/**
 * Strategy pattern interface for searching books.
 */
public interface SearchStrategy {
    List<Book> search(Collection<Book> books, String query);
}
