package TwoDimensionalArray;

public class Sumoftwo {
//q-3 some of all array
	public static void main(String [] args) {
		int [][] arr={{1,2,3},{3,2,4},{4,5,6}};
		
		int m=arr.length;
		int n=arr[0].length;
		
		int sum=0;
		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
        sum+=arr[i][j];
			}
		}
		System.out.println(sum);
	}

}
