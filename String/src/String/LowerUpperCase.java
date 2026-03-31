package String;

public class LowerUpperCase {

	public static void main(String [] args) {
		String s="Raghav garg IS 24 YEAR OLD";
		
//		System.out.println(s.toLowerCase());
//        s.toLowerCase(); ->nothing will happen
		System.out.println(s);
		System.out.println(s.toUpperCase());
		
		String a="abc";
		String b="xyz";
		//a.concat(b); ->noting
		System.out.println(a.concat(b));
		System.out.println(a);
		
		a=a.concat(b);
		System.out.println(a);

        }
}
