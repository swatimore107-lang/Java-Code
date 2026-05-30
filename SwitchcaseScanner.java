package datatypes;

import java.util.Scanner;

public class SwitchcaseScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter 1 for chrome browser");
		System.out.println("Enter 2 for edge browser");
		System.out.println("Enter 3 for firefox browser");

		int value = s1.nextInt();
		switch (value) {
		case 1:
			System.out.println("open chrome browser");
			break;
		case 2:
			System.out.println("open edge browser");
			break;
		case 3:
			System.out.println("open firefox browser");
			break;
		default:
			System.out.println("browser not open");
			s1.close();
		}

	}

}
