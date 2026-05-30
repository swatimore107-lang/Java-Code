package datatypes;

import java.util.Scanner;

public class CircumferenceUsingScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter value of r: ");
		int r= sc.nextInt();
		
		 double result =2*Math.PI*r;
		 
		System.out.println("result is: ");
	   
	    System.out.println(result);
	    
	    sc.close();
	    
	}

}
