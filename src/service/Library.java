package service;

import model.Book;
import model.Member;
import exception.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

/**
 * Core library service
 */
public class Library {

    private static final int MAX_BOOKS = 3;
    private static final int DUE_DAYS = 14;
    private static final double FINE_PER_DAY = 0.50;
    private static final double MAX_FINE_LIMIT = 10.0;

    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    public void registerMember(String memberId, Member member) {
        members.put(memberId, member);
    }

    public void checkoutBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        if (member == null)
            throw new MemberNotFoundException("Member not found");

        Book book = books.get(isbn);
        if (book == null)
            throw new BookNotFoundException("Book not found");

        if (!book.isAvailable())
            throw new CheckoutRuleViolationException("Book already checked out");

        if (member.getBorrowedBooks().size() >= MAX_BOOKS)
            throw new CheckoutRuleViolationException("Borrow limit exceeded");

        if (member.getFineBalance() > MAX_FINE_LIMIT)
            throw new CheckoutRuleViolationException("Outstanding fine too high");

        book.setAvailable(false);
        member.getBorrowedBooks().put(isbn, LocalDate.now());
        member.getBorrowingHistory().add(isbn);
    }

    public void returnBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        if (member == null)
            throw new MemberNotFoundException("Member not found");

        LocalDate checkoutDate = member.getBorrowedBooks().remove(isbn);
        if (checkoutDate == null)
            throw new CheckoutRuleViolationException("Book not borrowed");

        long overdueDays = ChronoUnit.DAYS.between(
                checkoutDate.plusDays(DUE_DAYS), LocalDate.now());

        if (overdueDays > 0) {
            member.addFine(overdueDays * FINE_PER_DAY);
        }

        books.get(isbn).setAvailable(true);
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    public double calculateFine(String memberId) {
        Member member = members.get(memberId);
        if (member == null)
            throw new MemberNotFoundException("Member not found");
        return member.getFineBalance();
    }
}
