package Termwork;
import java.util.ArrayList;
import java.util.Iterator;

public class RemoveEvenLength {

    public static void removeEvenLength(ArrayList<String> list) {
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String str = iterator.next();
            if (str.length() % 2 == 0) {
                iterator.remove();
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("date");
        list.add("fig");
        list.add("grape");

        System.out.println("Original list: " + list);

        removeEvenLength(list);

        System.out.println("List after removing even length strings: " + list);
    }
}

