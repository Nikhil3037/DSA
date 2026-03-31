package TwoDimensionalArray;

public class MaxinArray {

	//2-find largest element in 2D array
	public static void main(String [] args) {
		int [][] arr={{1,2,3},{3,2,4},{4,5,6}};
		
		int mx=Integer.MIN_VALUE;
		int m=arr.length;
		int n=arr[0].length;
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				mx=Math.max(mx,arr[i][j]);
			}
		}
		System.out.println(mx);
	}
}
