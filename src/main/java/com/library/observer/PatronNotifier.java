package com.library.observer;

import com.library.model.Book;
import com.library.model.Patron;
import com.library.util.LoggerUtil;

import java.util.logging.Logger;

/**
 * Observer implementation to notify a patron.
 */
public class PatronNotifier implements Observer {
    private static final Logger logger = LoggerUtil.getLogger(PatronNotifier.class);
    private final Patron patron;

    public PatronNotifier(Patron patron) {
        this.patron = patron;
    }

    @Override
    public void update(Book book, String message) {
        // In a real system, this might send an email.
        // For this assignment, we simply log the notification.
        logger.info("Notification sent to " + patron.getEmail() + " (" + patron.getName() + ")" + ": " + message + " (Book: " + book.getTitle() + ")");
    }
}
