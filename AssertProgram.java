package datatypes;

public class AssertProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int Rollno= 15;
		
		assert Rollno<20;
		System.out.println("condition 1 true ");
		System.out.println("Program execution continue");
		
		assert Rollno<30:"Condition 2 true";
		System.out.println("Execution continue");
		
		assert Rollno<3: "Rollno is less than 3is condition false";
		System.out.println("output");
		
		
	}

}
