package datatypes;



public class Exceptionprogram2 {

	public static void main(String[] args) {
		
		try
		{
		double d= 10/0;
		System.out.println(d);
		}
		catch(ArithmeticException  e2)
		{
			System.out.println("Arithmetic exception occur");
		}
		
		
	}

}
