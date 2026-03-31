package ArrayList;

public class RotateArray {

	//q-10... rotate the given array 'a' by k  steps, where  k is non negative
    //leetcode -189 solution
	    public void reverse(int [] nums,int i,int j){
	        while(i<=j){
	            int temp=nums[i];
	             nums[i]=nums[j];
	            nums[j]=temp;
	            i++;
	            j--;
	        }
	    }
	    public void rotate(int[] nums, int k) {
	        
	     int n=nums.length;

	      k=k%n;

	      reverse(nums,0,n-k-1);
	      reverse(nums,n-k,n-1);
	      reverse(nums,0,n-1);


	    }
	}

