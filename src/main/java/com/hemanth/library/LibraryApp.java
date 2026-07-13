package com.hemanth.library;

import com.hemanth.library.exception.BookNotAvailableException;
import com.hemanth.library.exception.BookNotFoundException;
import com.hemanth.library.exception.MemberNotFoundException;
import com.hemanth.library.model.Book;
import com.hemanth.library.model.Member;
import com.hemanth.library.service.LibraryService;
import com.hemanth.library.util.DataPersistence;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application class - Console-based UI for the Library Management System.
 * Demonstrates: User input handling, menu-driven program, exception handling,
 * integration of all components.
 *
 * Author: Hemanth Basetty
 */
public class LibraryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final LibraryService library = new LibraryService();

    public static void main(String[] args) {
        loadData();
        System.out.println("============================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM  v1.0");
        System.out.println("        by Hemanth Basetty");
        System.out.println("============================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: addBook(); break;
                case 2: removeBook(); break;
                case 3: searchBook(); break;
                case 4: displayAllBooks(); break;
                case 5: addMember(); break;
                case 6: displayAllMembers(); break;
                case 7: issueBook(); break;
                case 8: returnBook(); break;
                case 9: displayIssuedRecords(); break;
                case 10: showStatistics(); break;
                case 0: running = false; saveData(); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
        System.out.println("Thank you for using Library Management System!");
    }

    private static void showMenu() {
        System.out.println("\n------------ MAIN MENU ------------");
        System.out.println(" 1. Add Book");
        System.out.println(" 2. Remove Book");
        System.out.println(" 3. Search Book");
        System.out.println(" 4. Display All Books");
        System.out.println(" 5. Add Member");
        System.out.println(" 6. Display All Members");
        System.out.println(" 7. Issue Book");
        System.out.println(" 8. Return Book");
        System.out.println(" 9. View Issued Records");
        System.out.println("10. Library Statistics");
        System.out.println(" 0. Exit");
        System.out.println("----------------------------------");
    }

    // ─────────── Book Operations ───────────

    private static void addBook() {
        System.out.println("\n--- Add New Book ---");
        String id = readString("Book ID: ");
        String title = readString("Title: ");
        String author = readString("Author: ");
        String category = readString("Category: ");
        int copies = readInt("Total Copies: ");

        try {
            library.addBook(new Book(id, title, author, category, copies));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeBook() {
        System.out.println("\n--- Remove Book ---");
        String id = readString("Book ID to remove: ");
        try {
            library.removeBook(id);
        } catch (BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchBook() {
        System.out.println("\n--- Search Book ---");
        System.out.println("1. By ID   2. By Title   3. By Author   4. By Category");
        int opt = readInt("Search by: ");
        String query = readString("Enter search term: ");

        List<Book> results;
        switch (opt) {
            case 1:
                try {
                    Book book = library.searchBookById(query);
                    System.out.println(book);
                } catch (BookNotFoundException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                return;
            case 2: results = library.searchBooksByTitle(query); break;
            case 3: results = library.searchBooksByAuthor(query); break;
            case 4: results = library.searchBooksByCategory(query); break;
            default: System.out.println("Invalid option."); return;
        }
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void displayAllBooks() {
        System.out.println("\n--- All Books ---");
        List<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        books.forEach(System.out::println);
    }

    // ─────────── Member Operations ───────────

    private static void addMember() {
        System.out.println("\n--- Add New Member ---");
        String id = readString("Member ID: ");
        String name = readString("Name: ");
        String email = readString("Email: ");
        String phone = readString("Phone: ");

        try {
            library.addMember(new Member(id, name, email, phone));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayAllMembers() {
        System.out.println("\n--- All Members ---");
        List<Member> members = library.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        members.forEach(System.out::println);
    }

    // ─────────── Issue / Return ───────────

    private static void issueBook() {
        System.out.println("\n--- Issue Book ---");
        String bookId = readString("Book ID: ");
        String memberId = readString("Member ID: ");

        try {
            library.issueBook(bookId, memberId);
        } catch (BookNotFoundException | MemberNotFoundException | BookNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        System.out.println("\n--- Return Book ---");
        String bookId = readString("Book ID to return: ");
        try {
            library.returnBook(bookId);
        } catch (BookNotFoundException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayIssuedRecords() {
        System.out.println("\n--- Issued Books ---");
        Map<String, String> issued = library.getIssuedRecords();
        if (issued.isEmpty()) {
            System.out.println("No books currently issued.");
            return;
        }
        issued.forEach((bookId, memberId) ->
            System.out.println("Book ID: " + bookId + "  ->  Member ID: " + memberId));
    }

    private static void showStatistics() {
        System.out.println("\n--- Library Statistics ---");
        System.out.println("Total Books:    " + library.getTotalBooks());
        System.out.println("Total Members:  " + library.getTotalMembers());
        System.out.println("Books Issued:   " + library.getIssuedCount());
    }

    // ─────────── Persistence ───────────

    private static void loadData() {
        // Reflection-free load: DataPersistence returns empty maps if file missing
        // For simplicity in this console version, data is loaded into fresh service
        // on each run. Persistent maps can be injected by extending LibraryService
        // constructor (left as an enhancement exercise).
    }

    private static void saveData() {
        // Save hook - extend LibraryService to expose internal maps to enable this.
        System.out.println("(Session data held in memory. File persistence ready in DataPersistence.)");
    }

    // ─────────── Input Helpers ───────────

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
