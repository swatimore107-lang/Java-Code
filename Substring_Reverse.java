package datatypes;

public class Substring_Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a1 = "Grotechminds";
		String b1 = a1.substring(4);
		System.out.println(b1);

		String b2 = a1.substring(2, 8);
		System.out.println(b2);

		String reverse = " "; //initialize  string

		for (int i = a1.length()-1; i >= 0; i--) 
	// without a1.length -1 "StringIndexOutOfBoundsException:" occurs
		{
			// System.out.println(a1.charAt(i));
			char c1 = a1.charAt(i);
			reverse =reverse + c1;

		}
		System.out.println(reverse);

	}

}
