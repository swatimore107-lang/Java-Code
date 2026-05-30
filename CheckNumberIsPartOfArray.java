package datatypes;

public class CheckNumberIsPartOfArray {

	public static void main(String[] args) {
		
		int [] array1=new int[5];
		array1[0]=90;
		array1[1]=80;
		array1[2]=100;
		array1[3]=60;
		array1[4]=50;
		
		 int number=100;
		 
		 for(int i=0; i<array1.length; i++)
		 {
			 if( number==array1[i])
			 {
				 System.out.println("number 100 is part of array");
				 System.out.println("THeindex position of number is: " +i);
			 }
		
		 }
			

	}

}
