package Termwork;
import java.util.*;

public class p4main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int count = 0;

        for (int i = 0; i < s.length() - 2; i++) {  // Ensure there's room for '0(1+)0'
            if (s.charAt(i) == '0') {
                for (int j = i + 1; j < s.length() - 1; j++) {
                    if (s.charAt(j) == '1') {
                        for (int k = j + 1; k < s.length(); k++) {
                            if (s.charAt(k) == '0') {
                                count++;
                                i = k - 1;  // Move i to k-1 to avoid counting overlapping patterns
                                break;
                            }
                        }
                        break;
                    }
                }
            }
        }

        System.out.println(s + "-count=" + count);
    }
}
