package model;

import java.time.LocalDate;
import java.util.*;

/**
 * Represents a library member
 */
public class Member {
    private String memberId;
    private String name;
    private Map<String, LocalDate> borrowedBooks;
    private List<String> borrowingHistory;
    private double fineBalance;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBooks = new HashMap<>();
        this.borrowingHistory = new ArrayList<>();
        this.fineBalance = 0.0;
    }

    public Map<String, LocalDate> getBorrowedBooks() {
        return borrowedBooks;
    }

    public List<String> getBorrowingHistory() {
        return borrowingHistory;
    }

    public double getFineBalance() {
        return fineBalance;
    }

    public void addFine(double fine) {
        this.fineBalance += fine;
    }
}
