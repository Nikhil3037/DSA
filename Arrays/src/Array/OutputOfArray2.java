package Array;

import java.util.Scanner;

public class OutputOfArray2 {

	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter the array size :");
		int n=sc.nextInt();
		
	       int [] arr=new int[n];															
	       
	       for(int i=0;i<=n-1;i++)
	       {
	    	   arr[i]=sc.nextInt();
	       }
	       
	       
	       
	       for(int i=0;i<=n-1;i++)	
			{
				
				System.out.print(arr[i] +" ");
			}
	}
}
