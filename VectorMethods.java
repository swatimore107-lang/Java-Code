package datatypes;

import java.util.Vector;

public class VectorMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vector<String> v1 = new Vector<String>();
		// Note: element,elements
		v1.add("Seeta");
		v1.add("Geeta");
		v1.add("Reena");
		v1.add("Teena");
		v1.add("Meena");
		
		Vector<String> v2 = new Vector<String>();
		// Note: element,elements
		v2.add("Maths");
		v2.add("English");
		v2.add("Marathi");
		v2.add("Hindi");
		v2.add("Science");

		System.out.println(v2);
		
		v1.add("Ram"); //add element at end
		System.out.println(v1);
		v1.add(0, "Piyu"); //add element at end index 0
		System.out.println(v1);
		
		v1.addElement("Sham"); //add element at end
		System.out.println(v1);
		
		v1.addFirst("Seema");//add element at first
		System.out.println(v1);
		v1.addLast("Hema");//add element at end
		System.out.println(v1);
		
		v1.addAll(v2); //addcollection v2 into v1
		System.out.println(v1);
	}

}
