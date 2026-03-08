package com.library.service;

import com.library.model.Patron;
import com.library.repository.LibraryRepository;

/**
 * Service for managing patrons.
 */
public class PatronService {
    private final LibraryRepository repository;

    public PatronService(LibraryRepository repository) {
        this.repository = repository;
    }

    public void registerPatron(Patron patron) {
        repository.addPatron(patron);
    }

    public void updatePatron(Patron patron) {
        repository.addPatron(patron);
    }

    public Patron getPatron(String patronId) {
        return repository.getPatron(patronId);
    }

    public void viewBorrowHistory(String patronId) {
        Patron patron = repository.getPatron(patronId);
        if (patron != null) {
            System.out.println("Borrowing History for " + patron.getName() + ":");
            for (String record : patron.getBorrowingHistory()) {
                System.out.println("- " + record);
            }
        } else {
            System.out.println("Patron not found.");
        }
    }
}
