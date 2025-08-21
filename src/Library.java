import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    // View All Books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("⚠ No books available.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    // Search Book by ISBN
    public Book searchBookByISBN(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                return book;
            }
        }
        return null;
    }

    // Update Book Details
    public boolean updateBook(String isbn, String newTitle, String newAuthor) {
        Book book = searchBookByISBN(isbn);
        if (book != null) {
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
            return true;
        }
        return false;
    }

    // Delete Book
    public boolean deleteBook(String isbn) {
        Book book = searchBookByISBN(isbn);
        if (book != null) {
            books.remove(book);
            return true;
        }
        return false;
    }
}

