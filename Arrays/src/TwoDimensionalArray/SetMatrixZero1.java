package TwoDimensionalArray;

public class SetMatrixZero1 {
	//q14-given m * n integer matrix matrix, if an  element is  0, set its entire row and  column to 0's

//leetcode question 73 this is solution
	//ye solution optimize nahi he 2 method me he 
	    public void setZeroes(int[][] matrix) {
	        
	        int m = matrix.length, n = matrix[0].length;

	        int[][] helper = new int[m][n];

	        for (int i = 0; i < m; i++) {
	            for (int j = 0; j < n; j++) {
	                helper[i][j] = matrix[i][j];
	            }
	        }

	        for (int i = 0; i < m; i++) {
	            for (int j = 0; j < n; j++) {
	                if (helper[i][j] == 0) {

	                    for (int b = 0; b < n; b++) {
	                        matrix[i][b] = 0;
	                    }
	                    for (int a = 0; a < m; a++) {
	                        matrix[a][j] = 0;
	                    }
	                }
	            }
	        }
	    }
	}

