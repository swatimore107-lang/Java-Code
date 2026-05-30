package datatypes;

import java.util.Arrays;

public class CopyV1ToAorherWithReverseArray {

	public static void main(String[] args) {
		
		int [] input= new int[4];
		input[0]=10;
		input[1]=20;
		input[2]=30;
		input[3]=40;
		
		int [] output= new int[input.length];
		
		for(int i=0,j=3; i<output.length; i++,j--)
		{
		output[j]=input[i];
		}
		System.out.println("The input array is: " +Arrays.toString(input));
		System.out.println("The Output array is: " +Arrays.toString(output));
	}
	}


