package datatypes;

public class StringPalindrom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a1 = "radar";
		
		String reverse =""; //initialize  string

		for (int i = a1.length()-1; i >= 0; i--) 
	// without a1.length -1 "StringIndexOutOfBoundsException:" occurs
		{
			// System.out.println(a1.charAt(i));
			char c1 = a1.charAt(i);
			reverse =reverse + c1;
		}
		System.out.println("The input string is: " +a1);
		System.out.println("The output string is: " +reverse);

		if(a1.equals(reverse))
		{
			System.out.println("String is a palindrome");
		}
		else
		{
			System.out.println("String is not a palindrome");
		}
	}
	
}
	


