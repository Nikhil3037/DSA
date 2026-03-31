package Array;

public class FindSecondMax {

	public static void main(String [] args)
	{
		 int [] arr= {-10,-20,-30,-43,-132};
			
			int n=arr.length;
			int mx=Integer.MIN_VALUE;
			
			for(int i=0;i<n;i++)
			{
				if(arr[i]>mx) mx=arr[i];
				//mx=Math.max(mx,arr[i]);   ...diff above line same outp
			}
			
            int smx=Integer.MIN_VALUE;
			
			for(int i=0;i<n;i++)
			{
				if(arr[i]>smx && arr[i]!=mx) smx=arr[i]; 
				
//				if(arr[i] !=mx)
//				smx=Math.max(smx,arr[i]);   //...diff above line same outp
			}
			
			System.out.println(mx);
			System.out.println(smx);

		}
	}

