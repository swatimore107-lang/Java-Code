package datatypes;

public class NumberPresentMultipleTimeinArray {

	public static void main(String[] args) {
		
		int [] array = new int [5];
		array[0]=20;
		array[1]=50;
		array[2]=20;
		array[3]=40;
		array[4]=20;

		int number =20;
		
		for(int i=0; i<array.length; i++)
		 {
			 if( number==array[i])
			 {
				 System.out.println("number 20 is present in array");
				 System.out.println("index position of number is: " +i);
			 }

	}

	}
}
