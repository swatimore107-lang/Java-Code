package datatypes;

public class PrimitiveTypecasting {

	public static void main(String[] args) {


		//widening 
		 
		int a=80; 
		// implicitely
		double d=a;
		System.out.println(d);
		
		byte b=78; // explicitely
		long l= (long)a;
		System.out.println(l);
		
		// narrowing
		//only explicitely
		
		double d2=58.98;
		int a2 =(int)d2;
		System.out.println(a2);
		
		long l2=765432l;
		byte b2= (byte)l2;
		System.out.println(b2);
		

	}

}
