package com.library.service;

import com.library.model.Book;
import com.library.model.Patron;
import com.library.repository.LibraryRepository;
import com.library.util.LoggerUtil;

import java.util.logging.Logger;

/**
 * Service orchestrating the lending and returning of books.
 */
public class LendingService {
    private static final Logger logger = LoggerUtil.getLogger(LendingService.class);
    private final LibraryRepository repository;
    private final ReservationService reservationService;

    public LendingService(LibraryRepository repository, ReservationService reservationService) {
        this.repository = repository;
        this.reservationService = reservationService;
    }

    public boolean checkoutBook(String patronId, String isbn) {
        Patron patron = repository.getPatron(patronId);
        Book book = repository.getBook(isbn);

        if (patron == null) {
            logger.warning("Checkout failed: Patron ID " + patronId + " not found.");
            return false;
        }
        if (book == null) {
            logger.warning("Checkout failed: Book ISBN " + isbn + " not found.");
            return false;
        }

        if (!book.isAvailable()) {
            logger.warning("Checkout failed: Book '" + book.getTitle() + "' is currently unavailable.");
            return false;
        }

        book.setAvailable(false);
        patron.borrowBook(book);
        logger.info("Checkout successful: Patron '" + patron.getName() + "' borrowed '" + book.getTitle() + "'.");
        return true;
    }

    public boolean returnBook(String patronId, String isbn) {
        Patron patron = repository.getPatron(patronId);
        Book book = repository.getBook(isbn);

        if (patron == null || book == null) {
            logger.warning("Return failed: Invalid Patron or Book.");
            return false;
        }

        if (!patron.getBorrowedBooks().contains(book)) {
            logger.warning("Return failed: Patron did not borrow this book.");
            return false;
        }

        book.setAvailable(true);
        patron.returnBook(book);
        logger.info("Return successful: Patron '" + patron.getName() + "' returned '" + book.getTitle() + "'.");

        // Notify anyone waiting for this book
        reservationService.notifyReservers(book);

        return true;
    }
}
