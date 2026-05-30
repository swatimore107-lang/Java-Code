package datatypes;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CheckedExceptions3 {
	public static void main(String[] args) {
		
		try {	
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
			System.out.println("ex2 IndexOut Of Bounds");
		} 
		catch (NegativeArraySizeException v3)
		{
			System.out.println("ex3 Negative Array Size");	
		}


	}
}
