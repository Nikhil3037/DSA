package TwoDimensionalArray;

import java.util.ArrayList;
import java.util.List;

public class ArrayliststwoD {

	public static void main(String arr[]) {
		
		//1D  arrayList
		List<Integer> a=new ArrayList<>();
		a.add(10);   a.add(20);  a.add(30);
		
		List<Integer> b=new ArrayList<>();
		b.add(40);   b.add(50);  
		
		List<Integer> c=new ArrayList<>();		
		List<Integer> d=new ArrayList<>();
        d.add(60); 
        
        //this is 2D arraylist
		List<List<Integer>> l=new ArrayList<>();		
         l.add(a); l.add(b); l.add(c); l.add(d);
        
         
//         for(int i=0;i<a.size();i++) {
//        	 System.out.print(a.get(i)+" ");
//         }
         
         
//       for(int i=0;i<l.size();i++) {
//    	 System.out.println(l.get(i));
//     }
         //above 2 line it same print diff way
       for(int i=0;i<l.size();i++) {
    	   List<Integer> x=l.get(i);
    	   for(int j=0;j<x.size();j++) {
    		   System.out.print(x.get(j)+" ");
    	   }
    	   System.out.println();
       }

       
         
         //perticular index print karne ke liye...like that use in array list
//    	 System.out.println(l.get(1).get(1));

       
         


	}
}
