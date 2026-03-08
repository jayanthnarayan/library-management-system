package com.library.model;

import java.time.LocalDateTime;

/**
 * Represents a reservation for a book that is currently checked out.
 */
public class Reservation {
    private final Patron patron;
    private final Book book;
    private final LocalDateTime reservationDate;

    public Reservation(Patron patron, Book book) {
        this.patron = patron;
        this.book = book;
        this.reservationDate = LocalDateTime.now();
    }

    public Patron getPatron() {
        return patron;
    }

    public Book getBook() {
        return book;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }
}
