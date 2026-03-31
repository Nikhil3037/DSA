package TwoDimensionalArray;

public class ForEach {

	public static void main(String [] args) {
		int [] a= {4,7,2,8};
		for(int ele:a) {
			System.out.print(ele+" ");
		}
		System.out.println();
		
		//2D array me for nahi use hota uppar array jesa ..yesa use karna padta he 
		int[][] b= {{1,2,3},{4,5,6}};
		for(int[]ele:b) {
			for(int x:ele) {
				System.out.print(x+" ");
			}
			System.out.println();
		}
	}
}
