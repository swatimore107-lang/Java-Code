package datatypes;

public class StringBufferMethods {

	public static void main(String[] args) {
		 
		StringBuffer s1=new StringBuffer("");// 16 is default capacity
		int a=s1.capacity();
		System.out.println("default capacity :" +a);
		
		StringBuffer s2=new StringBuffer("Swati");
		StringBuffer s3=s2.append(1999);
		System.out.println(s3);
	
		
		
		
		System.out.println(s2.length()); //length()=9
		
		System.out.println(s2.delete(1, 3)); //delete()
		
		System.out.println(s2.reverse());  //reverse
		
		System.out.println(s2.capacity()); //capacity 16+5
		
		System.out.println(s2.charAt(4)); //999lits
		
		System.out.println(s2.substring(4)); //exclude starting 4 index
		
		System.out.println(s2.substring(2,5));//exclude  staring 2nd &ending from 5th index
		
		System.out.println(s2.replace(0, 2,"SWA"));
		
		StringBuffer s4=s1.insert(3, "age");//valid range offset 0<offset< length
		System.out.println(s4);

		
		
			
		
		
//		s1.append('A');
//		s1.append("swati");
//		s1.append(56.67);
//		s1.append(5.6f);
//		s1.append(340);
//		s1.append(234456756l);		
		//System.out.println(s2);
		
//		
//		StringBuffer s2=new StringBuffer("Automation");
//		s2.append(s1);
//		s2.append(45);
//		System.out.println(s2);
		

	}

}
