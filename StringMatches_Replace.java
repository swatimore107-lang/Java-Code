package datatypes;

public class StringMatches_Replace {

	public static void main(String[] args) {
	// code for matches
		String a="Automation";
		
	//to check string starts with a or not
		boolean m1=a.matches("A(.*)");
		System.out.println(m1);
	//to check string ends with n or not
		boolean m2=a.matches("(.*)n");
		System.out.println(m2);
	//to check in string m is present or not
		boolean m3=a.matches("(.*)m(.*)");
		System.out.println(m3);
	//to check in string v is present or not
		boolean m4=a.matches("(.*)v(.*)");
		System.out.println(m4);
		
   // code for Replace old char to new char
		
		String s1=a.replace('A', 'a');
		
		System.out.println("Replace old char A to new char a : " +s1);

   //code for Replace charSequence 
		String b="Automation Testing";
		String s2=b.replace("Automation", "Manual");
		System.out.println("Replace charSequence Automation to manual:  " +s2);
		
   // code for replace all remove capital letters
		String s3=a.replaceAll("[A-Z]", "");
		System.out.println("Remove Capital letters in Automation" +s3);
  // code for replace all remove smaller letters
		String s4=a.replaceAll("[a-z]", "");
		System.out.println("Remove Smaller letters in Automation: "+s4);
		
	}

}
