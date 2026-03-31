package String;

import java.util.Scanner;

public class ConvertInttostring {

	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter number :");
		int n=sc.nextInt();
//		String s=" "+n;// this is without using loop to print and with out bulit in method to print
		String s=Integer.toString(n); //buildin method to convert
		System.out.println(s);
		System.out.println(s.length());

	}
}
