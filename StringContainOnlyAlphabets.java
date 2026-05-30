package datatypes;

import java.util.Arrays;

public class StringContainOnlyAlphabets {

	public static void main(String[] args) {

		int countAlpha = 0;

		String a = "AutomationTesting";
		char[] c1 = a.toCharArray();
		System.out.println(Arrays.toString(c1));

		for (int i = 0; i < a.length(); i++) {
			boolean b = Character.isAlphabetic(c1[i]);
			//System.out.println(b);

			if (b == true) {

				countAlpha++;
			}
		}
		if (countAlpha == a.length()) {
			System.out.println("String Consist of only alphabets");
		} else {
			System.out.println("not only Alphabets");
		}

	}

}
