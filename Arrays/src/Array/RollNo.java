package Array;

//question 1 -35 less mark print their roll no...(rollno menas index)
public class RollNo {

	public static void main(String[] args)
	{
		int [] arr= {23,87,56,44,44,56,43,24,13,34};
		
		int n=arr.length;
		
		for(int i=0;i<n;i++)
		{
			if (arr[i]<35)
			
				System.out.println(i+" ");
			
		}
	}
}
