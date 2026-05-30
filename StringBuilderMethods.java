package datatypes;

public class StringBuilderMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuilder s1=new StringBuilder("");
		System.out.println(s1.capacity());
		
		StringBuilder s2=new StringBuilder("Automation");
		StringBuilder s3=s2.insert(10," Test");//valid range offset 0<offset< length
		
		System.out.println(s3);
		System.out.println(s2.append( 23));
		
		System.out.println(s2.charAt(5));
		
		System.out.println(s2.indexOf("t"));
		
		System.out.println(s2.isEmpty());
		
		System.out.println(s2.length());
		
		System.out.println(s2.substring(4));
		
		System.out.println(s2.substring(4,6));
		
		System.out.println(s2.delete(1, 5));
		
		System.out.println(s2.replace(0, 1, "a"));
		
		System.out.println(s2.reverse());
		
		
		
	}

}
