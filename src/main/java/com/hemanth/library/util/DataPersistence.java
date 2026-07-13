package com.hemanth.library.util;

import com.hemanth.library.model.Book;
import com.hemanth.library.model.Member;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Handles file persistence for books and members using Java Serialization.
 * Demonstrates: File I/O, Serialization, Exception handling with try-with-resources.
 */
public class DataPersistence {

    private static final String BOOKS_FILE = "data/books.dat";
    private static final String MEMBERS_FILE = "data/members.dat";
    private static final String ISSUED_FILE = "data/issued.dat";

    @SuppressWarnings("unchecked")
    public static Map<String, Book> loadBooks() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(BOOKS_FILE))) {
            return (Map<String, Book>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new HashMap<>();
        }
    }

    public static void saveBooks(Map<String, Book> books) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BOOKS_FILE))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Member> loadMembers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(MEMBERS_FILE))) {
            return (Map<String, Member>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new HashMap<>();
        }
    }

    public static void saveMembers(Map<String, Member> members) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(MEMBERS_FILE))) {
            oos.writeObject(members);
        } catch (IOException e) {
            System.err.println("Error saving members: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, String> loadIssuedRecords() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ISSUED_FILE))) {
            return (Map<String, String>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new HashMap<>();
        }
    }

    public static void saveIssuedRecords(Map<String, String> issued) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ISSUED_FILE))) {
            oos.writeObject(issued);
        } catch (IOException e) {
            System.err.println("Error saving issued records: " + e.getMessage());
        }
    }
}
