package TwoDimensionalArray;

public class Rowwisecolumwiseprintin {

	//q5-write a program to print the transpose of the matrix entered by the user and store it in a new matrix 
	public static void main(String [] arg) {
		
		int[][] arr= {{1,2},{3,4},{5,6}};
		int m=arr.length, n=arr[0].length;
		
		//row wise printing

//		for(int i=0;i<m;i++) {
//			for(int j=0;j<n;j++) {
//				System.out.print(arr[i][j]+" ");
//			}
//			System.out.println();
//		}
		
		
		//colum wise printting
		
//		for(int j=0;j<n;j++) {
//			for(int i=0;i<m;i++) {
//				System.out.print(arr[i][j]+" ");
//			}
//			System.out.println();
			
			
			
			//Storing
		
		//leetcode 867
			int [][] transpose=new int [n][m];

			for(int i=0;i<n;i++) {
				for(int j=0;j<m;j++) {
               
					transpose[i][j]=arr[j][i];
					System.out.print(transpose[i][j]+" ");
				}
				
				System.out.println();
			
	}
}
		}

	
