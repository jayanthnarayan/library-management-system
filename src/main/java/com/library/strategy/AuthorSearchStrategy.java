package com.library.strategy;

import com.library.model.Book;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Strategy to search books by author.
 */
public class AuthorSearchStrategy implements SearchStrategy {
    @Override
    public List<Book> search(Collection<Book> books, String query) {
        List<Book> result = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return result;
        }
        String lowerQuery = query.toLowerCase();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().contains(lowerQuery)) {
                result.add(book);
            }
        }
        return result;
    }
}
