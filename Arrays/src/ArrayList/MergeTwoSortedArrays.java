package ArrayList;

public class MergeTwoSortedArrays {
// q-13 merge two shorted Array 
	public static void main(String [] args)
	{
		int [] a= {11,22,33,44,55};
		int [] b= {26,54,78,90,99};
		
		int[] c=new int[a.length+b.length];
		int i=0,j=0,k=0;
		
		//merging
		while(i<a.length && j<b.length) {
			if(a[i]<=b[j]) {
				c[k]=a[i];
				i++;
				k++;
			}
			else {
				c[k]=b[j];
				j++;
				k++;
			}
			
			}
		if(i==a.length) {//how take element from b only
			while(j<b.length) {
				c[k]=b[j];
				j++; k++;
			}
		}
		if(j==b.length) {//how take element from b only
			while(i<a.length) {
				c[k]=b[i];
				i++; k++;
			}
			
			
		for(int ele:c) {
			System.out.print(ele+" ");
		}
	}
}
}
