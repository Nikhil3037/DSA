package TwoDimensionalArray;

public class SetMatrixZero2 {
	//q14-given m * n integer matrix matrix, if an  element is  0, set its entire row and  column to 0's

	//leetcode question 73 this is solution
	//ye solution optimize he
	    public void setZeroes(int[][] matrix) {
	        
	        int m = matrix.length, n = matrix[0].length;

	        boolean[] row = new boolean[m];
	        boolean[] col = new boolean[n];

	        // mark rows and columns
	        for (int i = 0; i < m; i++) {
	            for (int j = 0; j < n; j++) {
	                if (matrix[i][j] == 0) {
	                    row[i] = true;
	                    col[j] = true;
	                }
	            }
	        }

	        // set rows to 0
	        for (int i = 0; i < m; i++) {
	            if (row[i]) {
	                for (int j = 0; j < n; j++) {
	                    matrix[i][j] = 0;
	                }
	            }
	        }

	        // set columns to 0
	        for (int j = 0; j < n; j++) {
	            if (col[j]) {
	                for (int i = 0; i < m; i++) {
	                    matrix[i][j] = 0;
	                }
	            }
	        }
	    }
	}

