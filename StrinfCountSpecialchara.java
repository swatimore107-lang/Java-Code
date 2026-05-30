package datatypes;

public class StrinfCountSpecialchara {

	static int countOfSpecialChar = 0;
	static int countOfALpha = 0;
	static int countOfNumeric = 0;
	static int countOfSpace = 0;

	public static void main(String[] args) {
			String s1 = "Automation @ 65 batch";
			char[] c1 = s1.toCharArray();

			for (int i = 0; i < s1.length(); i++) {
				
				 boolean b1=        Character.isAlphabetic(c1[i]);
                 if(b1)
                 {
                         countOfALpha++;
                 }
         boolean b2=        Character.isDigit(c1[i]);
                 if(b2)
                 {
                         countOfNumeric++;
                 }
         boolean b3=        Character.isWhitespace(c1[i]);
                 if(b3)
                 {
                         countOfSpace++;
                 }
			}
			System.out.println("Length of the given String-> " + s1.length());
			countOfSpecialChar=s1.length()-(countOfALpha+countOfNumeric+countOfSpace);
			System.out.println("Count of Total countOfSpecialChar-> " + countOfSpecialChar);
	
	}
			
	}
	
	
