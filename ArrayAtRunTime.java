package datatypes;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayAtRunTime {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
	   System.out.println("Enetr the size of array ");
	   int [] rollno= new int[s.nextInt()];
	   
	   for (int i=0; i<rollno.length; i++)
	   {
		   System.out.println("Enter the value of array at the index position" +i);
		   rollno[i]=s.nextInt();
	   }
	   System.out.println("Final Array is: ");
	   System.out.println(Arrays.toString(rollno));
		
		

	}

}
