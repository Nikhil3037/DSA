package TwoDimensionalArray;

public class Search2Dmatrix1 {

	//Q-13-write an efficiant algorithum that searches for a value target in an m*n integer matric which has the following properties
	   //ye question ka ans he leetcode 240 ka ye solution he
	//ye solution time limit exceeded
	//but ye efficiant solution nahi he... same ye quetion searchmatrix2 file me efficiant solution he 
	public boolean searchMatrix(int[][] arr, int target) {
	        int m=arr.length ,n=arr[0].length;
	        for(int i=0;i<m;i++) {
	            for(int j=0;j<n;j++){
	                if(arr[i][j]==target) return true;
	            }
	        }
	        return false;
	        
	    }
	}

