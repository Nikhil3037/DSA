package String;

public class Interning {
//interning means array me same element store kiya to alag memory create hota he.
	//in string like "Raghav" there it store in one memory like direction it store in one 
	public static void main(String [] args) {
		String s="Raghav";
		String q="Raghav";
		
		String a=new String("Raghav");  //isse alag memory create hoti he 
		//Raghav->Madhav
		
//		s.charAt(0)='M';  //error
//		s.charAt(2)='d';  //error
		//s="Madhav";
		System.out.println(s);
	}
}
