import model.Book;
import model.Member;
import service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("101", "The Alchemist", "Paulo Coelho"));
        library.addBook(new Book("102", "Clean Code", "Robert Martin"));

        library.registerMember("M1", new Member("M1", "Alice"));

        library.checkoutBook("M1", "101");

        System.out.println("Available Books:");
        library.getAvailableBooks().forEach(System.out::println);

        library.returnBook("M1", "101");
        System.out.println("Fine: " + library.calculateFine("M1"));
    }
}
