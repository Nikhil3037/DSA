package String;

public class IndexOf {

	public static void main(String [] args) {
		String s="Nikhil Shinde";
		System.out.println(s.indent('e'));
		System.out.println(s.lastIndexOf('e'));
		
		String a="abc";
		String b="dbc";   
		
		System.out.println(a.compareTo(b));  //ye asscia value - karta a -b se or ouput deta he abc abcggg hoga to output 3 hoga kyu ki a-a=0 like same ka kuch nahi ggg ye diff he b me nahi he 

		
		String c="Nikhil Raghunath Shinde";
		System.out.println(c.contains("Shinde"));  //string me he kya //true
		System.out.println(c.startsWith("Nik"));
		System.out.println(c.endsWith("Shinde"));

	}
}
