package datatypes;

public class StringCountNumeric {

		static int countOfNumeric = 0;

		public static void main(String[] args) {
			String s1 = "Automation 65 batch";
			char[] c1 = s1.toCharArray();

			for (int i = 0; i < s1.length(); i++) {
				boolean b = Character.isDigit(c1[i]);
				if (b == true) {
					 countOfNumeric++;
				}

			}
			System.out.println("Length of the given String-> " + s1.length());
			System.out.println("Count of Total number-> " +  countOfNumeric);

		}
	}
