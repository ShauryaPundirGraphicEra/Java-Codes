package LAB;
import java.util.*;

public class p1 {
    public int Price;
    public String Author, Title;

    public p1() {
        Price = 100;
        Author = "Shaurya";
        Title = "50 Shades of Grey";
    }

    void display() {
        System.out.println("Title: " + Title);
        System.out.println("Author: " + Author);
        System.out.println("Price: " + Price);
    }

    public static void main(String[] args) {
        p1 book = new p1(); // Creating an object of class p1
        book.display(); // Calling the display method on the object
    }
}
