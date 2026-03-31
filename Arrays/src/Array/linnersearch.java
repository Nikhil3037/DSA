package Array;

import java.util.Scanner;

//q-5-- find  the element x in the array.Take array and x as input.
public class linnersearch {

	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Target element :");
		
		int x=sc.nextInt();
		
		System.out.println("Enter Array size :");
		
		int n=sc.nextInt();
		
		int[] arr=new int[n];
		
		System.out.println("Enter Array element");
		
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		
    //Solution
		boolean flag=true;
		for(int i=0;i<n;i++) {
			if(arr[i]==x)

				flag=true;
			    break;
		}

	
	if(flag==true) 	System.out.println("Element Found");
	else 	System.out.println("Element Not Found");


}
}
