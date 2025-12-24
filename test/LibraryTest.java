package test;


import org.junit.jupiter.api.Test;
import service.Library;
import model.Book;
import model.Member;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    @Test
    void testCheckoutAndReturn() {
        Library library = new Library();
        library.addBook(new Book("1", "Test Book", "Author"));
        library.registerMember("M1", new Member("M1", "John"));

        library.checkoutBook("M1", "1");
        assertEquals(0, library.getAvailableBooks().size());

        library.returnBook("M1", "1");
        assertEquals(1, library.getAvailableBooks().size());
    }

    @Test
    void testBorrowLimitExceeded() {
        Library library = new Library();
        library.registerMember("M1", new Member("M1", "John"));

        library.addBook(new Book("1", "B1", "A"));
        library.addBook(new Book("2", "B2", "A"));
        library.addBook(new Book("3", "B3", "A"));
        library.addBook(new Book("4", "B4", "A"));

        library.checkoutBook("M1", "1");
        library.checkoutBook("M1", "2");
        library.checkoutBook("M1", "3");

        assertThrows(RuntimeException.class,
                () -> library.checkoutBook("M1", "4"));
    }
}
