package datatypes;



public class Exceptionprogram1 {

	public static void main(String[] args) {
		
		String s1= "GroTechMinds";
		try
		{
			
		for (int i = 0; i < s1.length(); i++) {

			s1.charAt(12);
		}
		
		}
		catch(StringIndexOutOfBoundsException e1 )
		{
			System.out.println("No Char At given index");
			
		}
	
		
		
	}

}
