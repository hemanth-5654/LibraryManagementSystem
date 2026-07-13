package com.hemanth.library.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a library member who can borrow books.
 * Demonstrates: Encapsulation, LocalDate usage, Serializable.
 */
public class Member implements Serializable {

    private static final long serialVersionUID = 1L;

    private String memberId;
    private String name;
    private String email;
    private String phone;
    private LocalDate joinDate;
    private int booksBorrowed;

    public Member() {
    }

    public Member(String memberId, String name, String email, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.joinDate = LocalDate.now();
        this.booksBorrowed = 0;
    }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }

    public int getBooksBorrowed() { return booksBorrowed; }
    public void setBooksBorrowed(int booksBorrowed) { this.booksBorrowed = booksBorrowed; }

    public void incrementBorrowed() { this.booksBorrowed++; }
    public void decrementBorrowed() {
        if (this.booksBorrowed > 0) this.booksBorrowed--;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member)) return false;
        Member member = (Member) o;
        return Objects.equals(memberId, member.memberId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(memberId);
    }

    @Override
    public String toString() {
        return String.format(
            "Member[ID=%s, Name='%s', Email='%s', Phone='%s', Joined=%s, Borrowed=%d]",
            memberId, name, email, phone, joinDate, booksBorrowed
        );
    }
}
