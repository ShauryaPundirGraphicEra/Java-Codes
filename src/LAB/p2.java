package LAB;
import java.util.*;
public class p2 
{
    private int Price;
    private String Author, Title;

    public p2() 
    {
        Author = "Yogesh";
        Title = "XXX";
        Price = 1000;
    }
    public p2(int x)
    {
        Author = "Shaurya";
        Title = "50 Shades of Grey";   
    }

    void display() {
        System.out.println("Title: " + Title);
        System.out.println("Author: " + Author);
        System.out.println("Price: " + Price);
    }

    public static void main(String[] args) {
        p2 book = new p2(); // Creating an object of class p1
        p2 book2= new p2(5);
        book.display(); // Calling the display method on the object
        book2.display();
    }
}


