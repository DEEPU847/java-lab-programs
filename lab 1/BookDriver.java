// Model class representing a Book
class Book {
    // Instance fields
    private String title;
    private String author;
    private double price;
    private int pages;

    // 1. Default constructor (no parameters)
    public Book() {
        this.title = "Unknown Title";
        this.author = "Unknown Author";
        this.price = 0.0;
        this.pages = 0;
    }

    // 2. Overloaded constructor (title and author)
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 0.0;
        this.pages = 0;
    }

    // 3. Overloaded constructor (title, author, and price)
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = 0;
    }

    // 4. Fully parameterized constructor (all fields)
    public Book(String title, String author, double price, int pages) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = pages;
    }

    // Method to display book details
    public void displayDetails() {
        System.out.println("Title : " + title);
        System.out.println("Author: " + author);
        System.out.println("Price : Rs. " + price);
        System.out.println("Pages : " + pages);
        System.out.println("----------------------------------");
    }
}

// Driver class demonstrating every constructor
public class BookDriver {
    public static void main(String[] args) {
        // Default constructor
        Book book1 = new Book();
        System.out.println("Book 1 (Default Constructor):");
        book1.displayDetails();

        // Overloaded constructor (2 arguments)
        Book book2 = new Book("Clean Code", "Robert C. Martin");
        System.out.println("Book 2 (Overloaded Constructor - 2 args):");
        book2.displayDetails();

        // Overloaded constructor (3 arguments)
        Book book3 = new Book("Effective Java", "Joshua Bloch", 750.50);
        System.out.println("Book 3 (Overloaded Constructor - 3 args):");
        book3.displayDetails();

        // Fully parameterized constructor (4 arguments)
        Book book4 = new Book("Head First Java", "Kathy Sierra", 620.00, 720);
        System.out.println("Book 4 (Parameterized Constructor - 4 args):");
        book4.displayDetails();
    }
}