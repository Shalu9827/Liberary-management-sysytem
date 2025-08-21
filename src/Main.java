import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== 📚 Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ISBN");
            System.out.println("4. Update Book Details");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    library.addBook(new Book(title, author, isbn));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter ISBN to Search: ");
                    String searchIsbn = sc.nextLine();
                    Book foundBook = library.searchBookByISBN(searchIsbn);
                    if (foundBook != null) {
                        System.out.println("✅ Found: " + foundBook);
                    } else {
                        System.out.println("❌ Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ISBN to Update: ");
                    String updateIsbn = sc.nextLine();
                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();
                    if (library.updateBook(updateIsbn, newTitle, newAuthor)) {
                        System.out.println("✅ Book updated successfully!");
                    } else {
                        System.out.println("❌ Book not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter ISBN to Delete: ");
                    String deleteIsbn = sc.nextLine();
                    if (library.deleteBook(deleteIsbn)) {
                        System.out.println("✅ Book deleted successfully!");
                    } else {
                        System.out.println("❌ Book not found.");
                    }
                    break;

                case 6:
                    System.out.println("🚪 Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠ Invalid choice, try again.");
            }
        }
    }
}

