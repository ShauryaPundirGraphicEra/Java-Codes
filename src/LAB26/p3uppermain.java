package LAB26;
import java.util.*;

class p {
    String s;
    p(String st) {
        s = st;
    }
    String convert() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                result.append(Character.toLowerCase(ch));
            } else if (ch >= 'a' && ch <= 'z') {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
}

public class p3uppermain {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Enter the string:");
        String s = sc.nextLine();
        p p1 = new p(s);
        String n = p1.convert();
        System.out.println("The new string is: " + n);
    }
}
