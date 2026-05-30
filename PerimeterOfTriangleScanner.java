package datatypes;

import java.util.Scanner;

public class PerimeterOfTriangleScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter the value of side a");
		int a=s1.nextInt();
		System.out.println("Enter the value of side b");
		byte b=s1.nextByte();
		System.out.println("Enter the value of side c");
		double c=s1.nextDouble();
		System.out.println("Perimeter of triangle ");
		double P = a+b+c;
	    System.out.println(P);
	    s1.close();
	}

}
