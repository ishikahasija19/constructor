
public class Book1 {

    String title;
    String author;
    int price;
    boolean isAvailable;

    Book1() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0;
        this.isAvailable = true;
    }

    Book1(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.isAvailable = true;
    }

    void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("You have successfully borrowed the book: ");
        } else {
            System.out.println("Sorry, the book is currently not available.");
        }
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Availability: " + isAvailable);
    }

    public static void main(String[] args) {
        Book1 b1 = new Book1("Java", "James Gosling", 100);

        b1.borrowBook();
        b1.display();
    }
}
