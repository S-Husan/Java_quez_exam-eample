class Book {

    String title;
    String author;
    int bookId;
    boolean isIssued;

    public Book(String title, String author, int bookId) {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.isIssued = false;   
    }
    
    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println("Book issued successfully");
        } else {
            System.out.println("Book is already issued");
        }
    }

    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println("Book returned");
        } else {
            System.out.println("Book was not issued");
        }
    }

    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Book ID: " + bookId);
        System.out.println("Status: " + (isIssued ? "Issued" : "Available"));
    }
}

public class LibraryTest {
    public static void main(String[] args) {

        Book b1 = new Book("Java", "J S", 101);

        b1.displayBookDetails();
        System.out.println();

        b1.issueBook();
        b1.issueBook();
        System.out.println();

        b1.displayBookDetails();
        System.out.println();

        b1.returnBook();
        b1.returnBook();
    }
}
