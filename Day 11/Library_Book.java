import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean isAvailable;

    void displayStatus() {
        System.out.println("\n--- BOOK STATUS REPORT ---");
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        
        if (isAvailable) {
            System.out.println("Status    : Available to Borrow");
        } else {
            System.out.println("Status    : Already Borrowed/Issued");
        }
        System.out.println("--------------------------");
    }
}

public class Library_Book{
    public static void main(String[] args) {
        System.out.println("=== LIBRARY BOOK TRACKER ===");
        Scanner sc = new Scanner(System.in);

        Book b1 = new Book();

        System.out.print("Enter Book Title: ");
        b1.title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        b1.author = sc.nextLine();

        System.out.print("Is the book available right now? (true/false): ");
        b1.isAvailable = sc.nextBoolean();

        b1.displayStatus();

        sc.close();
    }
}
