package LAB;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
 
public class ExceptionMain {
     
    public static String isEven(int number) {
        return number%2==0?"Even":"Odd";
    }
 
    public static void main(String[] args)throws Exception{
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
//       try {
        System.out.println("Enter any number: ");
        int x = Integer.parseInt(br.readLine());
        System.out.println("HI");
        System.out.println(x+" is a "+isEven(x)+" number");
       }
       catch(Exception e)
       {
    	   System.out.println(e);       }
     }
}
