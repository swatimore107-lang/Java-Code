package datatypes;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CheckedExceptions {
	public static void main(String[] args) {
		
		try {
//			int a= 1/0;
//			System.out.println(a);
			
			Scanner sc1 = new Scanner(System.in);
			System.out.println(" size of your Array:");
			int number[] = new int[sc1.nextInt()];
			
		

			for (int i = 0; i < 6; i++) {
				System.out.println("value at index position->" + i);
				number[i] = sc1.nextInt();
				System.out.print("Final Array is :");
				System.out.println(Arrays.toString(number));
			}
		}
		catch (InputMismatchException v1)
		{
			System.out.println("ex1 input missmatch ");
		} 
		catch (ArrayIndexOutOfBoundsException v2)
		{
			System.out.println("ex2");
		} 
		catch (NegativeArraySizeException v3)
		{
			System.out.println("ex3");	
		}
//		 catch (ArithmeticException v4) 
//		{
//				System.out.println("ex4");
//			
//		}

	}
}
