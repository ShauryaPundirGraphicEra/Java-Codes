package Termwork;
import java.util.*;

public class p5main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		StringBuilder sb=new StringBuilder(s);
		for(int i=0;i<sb.length();i++)
		{
			if(sb.charAt(i)=='a' || sb.charAt(i)=='e'  || sb.charAt(i)=='i'  || sb.charAt(i)=='o'  ||sb.charAt(i)=='u')
			{
				sb.deleteCharAt(i);
				i--;
			}
		}
		System.out.println("The new string is:"+sb);
	}

}
