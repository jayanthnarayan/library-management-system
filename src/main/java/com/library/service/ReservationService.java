package com.library.service;

import com.library.model.Book;
import com.library.model.Patron;
import com.library.model.Reservation;
import com.library.observer.Observer;
import com.library.observer.PatronNotifier;
import com.library.repository.LibraryRepository;
import com.library.util.LoggerUtil;

import java.util.List;
import java.util.logging.Logger;

/**
 * Service for managing book reservations.
 */
public class ReservationService {
    private static final Logger logger = LoggerUtil.getLogger(ReservationService.class);
    private final LibraryRepository repository;

    public ReservationService(LibraryRepository repository) {
        this.repository = repository;
    }

    public void reserveBook(String patronId, String isbn) {
        Patron patron = repository.getPatron(patronId);
        Book book = repository.getBook(isbn);

        if (patron == null || book == null) {
            logger.warning("Reservation failed: Patron or Book not found.");
            return;
        }

        if (book.isAvailable()) {
            logger.info("Book is currently available. No need to reserve. Please checkout.");
            return;
        }

        Reservation reservation = new Reservation(patron, book);
        repository.addReservation(reservation);
        logger.info("Reservation created for patron: " + patron.getName() + " for book: " + book.getTitle());
    }

    public void notifyReservers(Book book) {
        List<Reservation> reservations = repository.getReservationsForBook(book);
        if (reservations.isEmpty()) {
            return;
        }
        
        // Notify all and remove their reservations
        for (Reservation r : reservations) {
            Observer notifier = new PatronNotifier(r.getPatron());
            notifier.update(book, "The book you reserved is now available!");
            repository.removeReservation(r);
            logger.info("Reservation fulfilled and removed for " + r.getPatron().getName());
        }
    }
}
