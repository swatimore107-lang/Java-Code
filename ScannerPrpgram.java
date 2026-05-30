package datatypes;

import java.util.Scanner;

public class ScannerPrpgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s= new Scanner (System.in);
		System.out.println("Enter value of a: ");
		  int a= s.nextInt();
		  
		  System.out.println("Enter valueof b: ");
		  int b= s.nextInt();
		  
		  System.out.println("Addition Result is: ");
		  int sum=a+b;
		  System.out.println(sum);
		  System.out.println("Substraction Result is: ");
		  int sub=a-b;
		  System.out.println(sub);
		  s.close();
		  
	}

}
