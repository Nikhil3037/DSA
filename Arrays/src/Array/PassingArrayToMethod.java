package Array;

public class PassingArrayToMethod {

	
	//this is pass by reference in array ..it gone pass by reference......in normal it pass by value jata he int me like
	public static void main(String [] args)
	{
		int [] arr= {10,20,30,40};
		System.out.println(arr[0]);
		
		change(arr);
		System.out.println(arr[0]);
	}
	
	public static void change(int [] arr) {   //change(int [] x ) ye x se bhi ho ta he array me arr ,x se modify kar sakte he 
		arr[0]=90;
	}
}
