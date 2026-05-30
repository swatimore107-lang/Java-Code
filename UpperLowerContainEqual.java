package datatypes;

public class UpperLowerContainEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "grotechminds";
		String s1 = a.toUpperCase();
		System.out.println(s1);

		String b = "ASSIGNMENT80";
		String s2 = b.toLowerCase();
		System.out.println(s2);

		String c = "Manual";
		boolean s3 = c.equals("manual");
		System.out.println(s3);

		String d = "Automation";
		boolean s4 = d.equalsIgnoreCase("automation");
		System.out.println(s4);

		String e = "Coding Program";
		boolean s5 = e.contains("Program");
		System.out.println(s5);
	}

}
