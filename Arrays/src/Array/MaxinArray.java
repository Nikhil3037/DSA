package Array;

public class MaxinArray {

	//q-6 maximum array element find
	public static void main(String [] args)
	{
//		int [] arr= {10,20,30,34,24,132,43,132};
//		
//		int n=arr.length;
//		int mx=arr[0];
//		
//		for(int i=..1;i<n;i++)
//		{
//			if(arr[i]>mx) mx=arr[i];
//		}
//		
//		System.out.println(mx);
		
		
		
//		Method 2
		
    int [] arr= {-10,-20,-30,-43,-132};
		
		int n=arr.length;
		int mx=Integer.MIN_VALUE;
		
		for(int i=0;i<n;i++)
		{
			if(arr[i]>mx) mx=arr[i];
			//mx=Math.max(mx,arr[i]);   ...diff above line same outp
		}
		
		System.out.println(mx);
	}
}
