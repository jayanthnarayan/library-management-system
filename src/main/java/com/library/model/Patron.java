package com.library.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a Patron of the library.
 */
public class Patron {
    private final String patronId;
    private String name;
    private String email;
    private final List<Book> borrowedBooks;
    private final List<String> borrowingHistory;

    public Patron(String patronId, String name, String email) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
        this.borrowedBooks = new ArrayList<>();
        this.borrowingHistory = new ArrayList<>();
    }

    public String getPatronId() {
        return patronId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public List<String> getBorrowingHistory() {
        return borrowingHistory;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        borrowingHistory.add("Borrowed: " + book.getTitle() + " (" + book.getIsbn() + ")");
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        borrowingHistory.add("Returned: " + book.getTitle() + " (" + book.getIsbn() + ")");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patron patron = (Patron) o;
        return Objects.equals(patronId, patron.patronId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patronId);
    }

    @Override
    public String toString() {
        return "Patron{" +
                "id='" + patronId + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
