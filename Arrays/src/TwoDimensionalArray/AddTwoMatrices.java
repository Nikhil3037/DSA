package TwoDimensionalArray;

public class AddTwoMatrices {

	//q4-add two matrix
	public static void main(String [] args)
	{
		int [][] a= {{1,2,3},{3,5,66},{22,4,9}};
		int [][] b= {{3,5,6},{43,55,66},{622,46,95}};
		
		int m=a.length;
		int n=b[0].length;
		int [][] res=new int [m][n];

		for(int i=0;i<m;i++) {
			for(int j=0;j<n;j++) {
				res[i][j]=a[i][j]+b[i][j];
			}
		}
			
			for(int i=0;i<m;i++) {
				for(int j=0;j<n;j++) {
					System.out.print(res[i][j]+" ");
				}
				System.out.println();
		}	
	}
}
