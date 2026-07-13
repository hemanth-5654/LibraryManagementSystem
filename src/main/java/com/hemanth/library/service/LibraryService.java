package com.hemanth.library.service;

import com.hemanth.library.exception.BookNotAvailableException;
import com.hemanth.library.exception.BookNotFoundException;
import com.hemanth.library.exception.MemberNotFoundException;
import com.hemanth.library.model.Book;
import com.hemanth.library.model.Member;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Core library service handling books, members, and issue/return operations.
 * Demonstrates: Collections (HashMap, ArrayList), Stream API,
 * custom exceptions, business logic separation.
 */
public class LibraryService {

    private final Map<String, Book> books = new HashMap<>();
    private final Map<String, Member> members = new HashMap<>();
    // Track which member has which book
    private final Map<String, String> issuedBooks = new HashMap<>(); // bookId -> memberId

    // ───────────── Book Operations ─────────────

    public void addBook(Book book) {
        if (books.containsKey(book.getBookId())) {
            throw new IllegalArgumentException(
                "Book with ID " + book.getBookId() + " already exists.");
        }
        books.put(book.getBookId(), book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void removeBook(String bookId) {
        Book book = books.remove(bookId);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + bookId + " not found.");
        }
        issuedBooks.remove(bookId);
        System.out.println("Book removed: " + book.getTitle());
    }

    public Book searchBookById(String bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            throw new BookNotFoundException("Book with ID " + bookId + " not found.");
        }
        return book;
    }

    public List<Book> searchBooksByTitle(String title) {
        String lower = title.toLowerCase();
        return books.values().stream()
            .filter(b -> b.getTitle().toLowerCase().contains(lower))
            .collect(Collectors.toList());
    }

    public List<Book> searchBooksByAuthor(String author) {
        String lower = author.toLowerCase();
        return books.values().stream()
            .filter(b -> b.getAuthor().toLowerCase().contains(lower))
            .collect(Collectors.toList());
    }

    public List<Book> searchBooksByCategory(String category) {
        String lower = category.toLowerCase();
        return books.values().stream()
            .filter(b -> b.getCategory().toLowerCase().contains(lower))
            .collect(Collectors.toList());
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    // ───────────── Member Operations ─────────────

    public void addMember(Member member) {
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException(
                "Member with ID " + member.getMemberId() + " already exists.");
        }
        members.put(member.getMemberId(), member);
        System.out.println("Member added: " + member.getName());
    }

    public Member getMember(String memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new MemberNotFoundException(
                "Member with ID " + memberId + " not found.");
        }
        return member;
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    // ───────────── Issue / Return ─────────────

    public void issueBook(String bookId, String memberId) {
        Book book = searchBookById(bookId);
        Member member = getMember(memberId);

        if (book.getAvailableCopies() <= 0) {
            throw new BookNotAvailableException(
                "Book '" + book.getTitle() + "' is currently unavailable.");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        if (book.getAvailableCopies() == 0) {
            book.setIssued(true);
        }
        member.incrementBorrowed();
        issuedBooks.put(bookId, memberId);

        System.out.println("Book '" + book.getTitle() + "' issued to " + member.getName());
    }

    public void returnBook(String bookId) {
        Book book = searchBookById(bookId);
        String memberId = issuedBooks.get(bookId);

        if (memberId == null) {
            throw new IllegalStateException(
                "Book " + bookId + " was not issued to anyone.");
        }

        Member member = getMember(memberId);
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        book.setIssued(false);
        member.decrementBorrowed();
        issuedBooks.remove(bookId);

        System.out.println("Book '" + book.getTitle() + "' returned by " + member.getName());
    }

    public Map<String, String> getIssuedRecords() {
        return new HashMap<>(issuedBooks);
    }

    public int getTotalBooks() {
        return books.size();
    }

    public int getTotalMembers() {
        return members.size();
    }

    public int getIssuedCount() {
        return issuedBooks.size();
    }
}
