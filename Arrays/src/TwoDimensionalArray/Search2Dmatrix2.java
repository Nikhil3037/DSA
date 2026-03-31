package TwoDimensionalArray;

public class Search2Dmatrix2 {

	//Q-13-write an efficiant algorithum that searches for a value target in an m*n integer matric which has the following properties
	   //ye question ka ans he leetcode 240 ka ye solution he
	//ye efficiant and he 
	
	    public boolean searchMatrix(int[][] arr, int target) {
	        int m=arr.length ,n=arr[0].length;
	       int i=0, j=n-1;
	       while(i<m && j>=0){
	            if(arr[i][j]==target)  return true;
	            else if(arr[i][j]>target){  //go to
	                 j--;
	            }
	            else{ //go down
	             i++;
	            }
	       }
	       return false;
	}
	}
	
