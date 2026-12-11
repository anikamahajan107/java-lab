import java.math.BigDecimal;
import java.util.ArrayList;

public class LibraryBookInventory {
    private static class Book {
        private final String isbn;
        private final String title;
        private final String author;
        private final BigDecimal price;

        Book(String isbn, String title, String author, BigDecimal price) {
            this.isbn = isbn;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public String getIsbn() { return isbn; }
        @Override
        public String toString() {
            return isbn + " | " + title + " | " + author + " | " + price;
        }
    }

    private final ArrayList<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        if (searchByIsbn(book.getIsbn()) != null) {
            System.out.println("A book with ISBN " + book.getIsbn() + " already exists.");
            return false;
        }
        books.add(book);
        return true;
    }

    public Book searchByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) return book;
        }
        return null;
    }

    public boolean removeByIsbn(String isbn) {
        Book book = searchByIsbn(isbn);
        return book != null && books.remove(book);
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library inventory is empty.");
            return;
        }
        for (Book book : books) System.out.println(book);
    }

    public static void main(String[] args) {
        LibraryBookInventory library = new LibraryBookInventory();
        library.addBook(new Book("B101", "Java Basics", "A. Kumar", new BigDecimal("450.00")));
        library.addBook(new Book("B102", "Data Structures", "M. Shah", new BigDecimal("600.00")));
        library.addBook(new Book("B103", "Algorithms", "R. Das", new BigDecimal("700.00")));
        library.addBook(new Book("B102", "Duplicate", "Unknown", new BigDecimal("100.00")));

        System.out.println("Search for B102: " + library.searchByIsbn("B102"));
        library.removeByIsbn("B101");
        System.out.println("Books remaining:");
        library.displayAllBooks();
    }
}