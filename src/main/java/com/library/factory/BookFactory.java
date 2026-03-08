package com.library.factory;

import com.library.model.Book;

/**
 * Factory pattern for creating Book instances.
 */
public class BookFactory {

    /**
     * Creates a new Book instance.
     *
     * @param title           The title of the book.
     * @param author          The author of the book.
     * @param isbn            The ISBN of the book.
     * @param publicationYear The year the book was published.
     * @return A new Book instance.
     */
    public static Book createBook(String title, String author, String isbn, int publicationYear) {
        return new Book(title, author, isbn, publicationYear);
    }
}
