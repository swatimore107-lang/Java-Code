package datatypes;

import java.util.HashSet;
import java.util.Set;

public class FindAsciiValuesAppleBanana {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1= "Apple";
		System.out.println(s1.hashCode());

//		int a='A';
//		System.out.println(a);
//		
		String s2= "Banana";
		System.out.println(s2.hashCode());
		
		Set<String>s3= new HashSet<>();
		s3.add("Apple");
		s3.add("Banana");
		
		System.out.println(s3);
		
	}

}
