package datatypes;

import java.util.Arrays;

public class stringCountAlphabets {

	static int countOfALpha = 0;

	public static void main(String[] args) {
		String s1 = "Automation 65 batch";
		char[] c1 = s1.toCharArray();

		for (int i = 0; i < s1.length(); i++) {
			boolean b = Character.isAlphabetic(c1[i]);
			if (b == true) {
				countOfALpha++;
			}

		}
		System.out.println("Length of the given String-> " + s1.length());
		System.out.println("Count of Total alphabets-> " + countOfALpha);

	}
}
