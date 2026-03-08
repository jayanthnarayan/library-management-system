package com.library;

import com.library.factory.BookFactory;
import com.library.model.Book;
import com.library.model.Patron;
import com.library.repository.LibraryRepository;
import com.library.service.BookService;
import com.library.service.LendingService;
import com.library.service.PatronService;
import com.library.service.ReservationService;
import com.library.strategy.AuthorSearchStrategy;
import com.library.strategy.SearchStrategy;
import com.library.strategy.TitleSearchStrategy;

import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    
    // Services
    private static BookService bookService;
    private static PatronService patronService;
    private static ReservationService reservationService;
    private static LendingService lendingService;

    public static void main(String[] args) {
        initServices();
        
        System.out.println("Initializing Library Management System...");
        
        // Add some initial data so the library isn't completely empty
        seedData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getUserIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    registerPatron();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    checkoutBook();
                    break;
                case 5:
                    returnBook();
                    break;
                case 6:
                    reserveBook();
                    break;
                case 7:
                    viewBorrowHistory();
                    break;
                case 8:
                    System.out.println("Exiting Library Management System...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 8.");
            }
            System.out.println(); // Blank line for readability
        }
    }

    private static void initServices() {
        LibraryRepository repository = LibraryRepository.getInstance();
        bookService = new BookService(repository);
        patronService = new PatronService(repository);
        reservationService = new ReservationService(repository);
        lendingService = new LendingService(repository, reservationService);
    }
    
    private static void seedData() {
        Book book1 = BookFactory.createBook("Clean Code", "Robert C. Martin", "978-0132350884", 2008);
        Book book2 = BookFactory.createBook("Effective Java", "Joshua Bloch", "978-0134685991", 2017);
        bookService.addBook(book1);
        bookService.addBook(book2);

        Patron patron1 = new Patron("P001", "Alice Smith", "alice@example.com");
        patronService.registerPatron(patron1);
    }

    private static void printMenu() {
        System.out.println("===== Library Management System =====");
        System.out.println("1. Add Book");
        System.out.println("2. Register Patron");
        System.out.println("3. Search Book");
        System.out.println("4. Checkout Book");
        System.out.println("5. Return Book");
        System.out.println("6. Reserve Book");
        System.out.println("7. View Patron Borrow History");
        System.out.println("8. Exit");
        System.out.println("=====================================");
    }

    private static void addBook() {
        System.out.println("--- Add Book ---");
        String title = getUserStringInput("Enter title: ");
        String author = getUserStringInput("Enter author: ");
        String isbn = getUserStringInput("Enter ISBN: ");
        int year = getUserIntInput("Enter publication year: ");

        Book book = BookFactory.createBook(title, author, isbn, year);
        bookService.addBook(book);
        System.out.println("Book added successfully.");
    }

    private static void registerPatron() {
        System.out.println("--- Register Patron ---");
        String name = getUserStringInput("Enter patron name: ");
        String email = getUserStringInput("Enter email: ");
        
        // Generate a simple patron ID prefixing 'P' to a short random string
        String patronId = "P" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        
        Patron patron = new Patron(patronId, name, email);
        patronService.registerPatron(patron);
        System.out.println("Patron registered successfully with ID: " + patronId);
    }

    private static void searchBook() {
        System.out.println("--- Search Book ---");
        System.out.println("Search by: ");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. ISBN");
        
        int choice = getUserIntInput("Enter your choice: ");
        
        if (choice == 1) {
            String title = getUserStringInput("Enter title to search: ");
            List<Book> books = bookService.searchBooks(new TitleSearchStrategy(), title);
            printBooks(books);
        } else if (choice == 2) {
            String author = getUserStringInput("Enter author to search: ");
            List<Book> books = bookService.searchBooks(new AuthorSearchStrategy(), author);
            printBooks(books);
        } else if (choice == 3) {
            String isbn = getUserStringInput("Enter ISBN to search: ");
            // We can retrieve it directly by ISBN
            Book book = bookService.getBookByIsbn(isbn);
            if (book != null) {
                System.out.println("Found: " + book);
            } else {
                System.out.println("No matching books found.");
            }
        } else {
            System.out.println("Invalid search option.");
        }
    }

    private static void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    private static void checkoutBook() {
        System.out.println("--- Checkout Book ---");
        String patronId = getUserStringInput("Enter Patron ID: ");
        String isbn = getUserStringInput("Enter Book ISBN: ");

        lendingService.checkoutBook(patronId, isbn);
    }

    private static void returnBook() {
        System.out.println("--- Return Book ---");
        String patronId = getUserStringInput("Enter Patron ID: ");
        String isbn = getUserStringInput("Enter Book ISBN: ");

        lendingService.returnBook(patronId, isbn);
    }

    private static void reserveBook() {
        System.out.println("--- Reserve Book ---");
        String patronId = getUserStringInput("Enter Patron ID: ");
        String isbn = getUserStringInput("Enter Book ISBN: ");

        reservationService.reserveBook(patronId, isbn);
    }

    private static void viewBorrowHistory() {
        System.out.println("--- View Borrow History ---");
        String patronId = getUserStringInput("Enter Patron ID: ");
        
        patronService.viewBorrowHistory(patronId);
    }

    // --- Helper Methods for Input ---
    
    private static String getUserStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getUserIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
