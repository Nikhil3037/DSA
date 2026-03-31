package TwoDimensionalArray;

public class FlippingMatrix {

	//q12- score after flipping matrix
	//ye leetcode ka solution he no-861
	
	    public int matrixScore(int[][] grid) {
	        int m = grid.length;
	        int n = grid[0].length;

	        // Step 1: Make first column all 1s (flip rows if needed)
	        for (int i = 0; i < m; i++) {
	            if (grid[i][0] == 0) {
	                for (int j = 0; j < n; j++) {
	                    grid[i][j] = (grid[i][j] == 0) ? 1 : 0;
	                }
	            }
	        }

	        // Step 2: Flip columns if zeros > ones
	        for (int j = 1; j < n; j++) {
	            int noOfZeroes = 0, noOfOnes = 0;

	            for (int i = 0; i < m; i++) {
	                if (grid[i][j] == 0) noOfZeroes++;
	                else noOfOnes++;
	            }

	            if (noOfZeroes > noOfOnes) {
	                for (int i = 0; i < m; i++) {
	                    grid[i][j] = (grid[i][j] == 0) ? 1 : 0;
	                }
	            }
	        }

	        // Step 3: Calculate score
	        int score = 0;

	        for (int i = 0; i < m; i++) {
	            int rowValue = 0;
	            for (int j = 0; j < n; j++) {
	                rowValue = rowValue * 2 + grid[i][j];
	            }
	            score += rowValue;
	        }

	        return score;
	    }
	}

