package com.library.observer;

import com.library.model.Book;

/**
 * Observer interface for receiving notifications.
 */
public interface Observer {
    void update(Book book, String message);
}
