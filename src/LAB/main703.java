package LAB;
import java.util.*;
class converto {
	    void arrayF(int a[]) {
	        int p;
	        for (int i = 0; i < a.length; i++) {
	            for (int j = i + 1; j < a.length; j++) {
	                if (a[i] > a[j]) {
	                    p = a[i];
	                    a[i] = a[j];
	                    a[j] = p;
	                }
	            }
	        }
	        System.out.println("The sorted array is:");
	        for (int i = 0; i < a.length; i++) {
	            System.out.print(a[i] + " ");
	        }
	        System.out.println();
	    }

	    void arrayF(int a[], int b) {
	        int arr[] = new int[a.length + 1];
	        for (int i = 0; i < a.length; i++) {
	            arr[i] = a[i];
	        }
	        arr[a.length] = b;
	        System.out.println("The array with added element is:");
	        for (int i = 0; i < arr.length; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        System.out.println();
	    }
	}

public class main703 {

	public static void main(String[] args)
	{
		int n;
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the value of n");
		n=sc.nextInt();
		int arr[]=new int[n] ;
		System.out.println("Enter the Value in array");
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the value of b");
		int b=sc.nextInt();
		converto c1=new converto();
		c1.arrayF(arr);
		c1.arrayF(arr,b);
		
	}

}
