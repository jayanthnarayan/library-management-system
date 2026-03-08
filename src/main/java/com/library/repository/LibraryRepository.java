package com.library.repository;

import com.library.model.Book;
import com.library.model.Patron;
import com.library.model.Reservation;

import java.util.*;

/**
 * Singleton repository acting as the central in-memory database for the library.
 */
public class LibraryRepository {
    private static LibraryRepository instance;

    // In-memory collections
    private final Map<String, Book> booksByIsbn;
    private final Map<String, Patron> patronsById;
    private final List<Reservation> activeReservations;

    private LibraryRepository() {
        booksByIsbn = new HashMap<>();
        patronsById = new HashMap<>();
        activeReservations = new ArrayList<>();
    }

    public static synchronized LibraryRepository getInstance() {
        if (instance == null) {
            instance = new LibraryRepository();
        }
        return instance;
    }

    public void addBook(Book book) {
        booksByIsbn.put(book.getIsbn(), book);
    }

    public void removeBook(String isbn) {
        booksByIsbn.remove(isbn);
    }

    public Book getBook(String isbn) {
        return booksByIsbn.get(isbn);
    }

    public Collection<Book> getAllBooks() {
        return booksByIsbn.values();
    }

    public void addPatron(Patron patron) {
        patronsById.put(patron.getPatronId(), patron);
    }

    public void removePatron(String patronId) {
        patronsById.remove(patronId);
    }

    public Patron getPatron(String patronId) {
        return patronsById.get(patronId);
    }

    public Collection<Patron> getAllPatrons() {
        return patronsById.values();
    }

    public void addReservation(Reservation reservation) {
        activeReservations.add(reservation);
    }

    public void removeReservation(Reservation reservation) {
        activeReservations.remove(reservation);
    }

    public List<Reservation> getReservationsForBook(Book book) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : activeReservations) {
            if (r.getBook().equals(book)) {
                result.add(r);
            }
        }
        return result;
    }
}
