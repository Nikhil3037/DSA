package ArrayList;

public class NextGretestElement {
//q14-next gretest element
	public static void main(String [] args) {
		int[] arr= {22,44,51,11,53,65,21,32,31};
		int n=arr.length;
		int[] ans=new int[n];
		ans[n-1]=-1;
		
		//method 1-optimize nahi he

//		for(int i=0;i<n-1;i++) {
//			int mx=Integer.MIN_VALUE;
//			for(int j=i+1;j<n;j++) {
//				mx=Math.max(mx, arr[j]);
//			}
//			ans[i]=mx;
//		}
//		
//		for(int ele:arr) {
//			System.out.print(ele+" ");
//		}
//		
//		System.out.println();
//	
//	for(int ele:ans) {
//		System.out.print(ele+" ");
//	}
//	
//	System.out.println();
  
		//Method 2-Optimised
		int nge=arr[n-1];
		for(int i=n-2;i>=0;i--) {
			ans[i]=nge;
			nge=Math.max(nge, arr[i]);
		}
		
		for(int ele:arr) {
			System.out.print(ele+" ");
		}
		
		System.out.println();
	
	for(int ele:ans) {
		System.out.print(ele+" ");
	}
	
	System.out.println();
	}
	}
