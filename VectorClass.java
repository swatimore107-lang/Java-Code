package datatypes;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class VectorClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vector<String> v1 = new Vector<String>();
		// Note: element,elements
		v1.add("Seeta");
		v1.add("Geeta");
		v1.add("Reena");
		v1.add("Teena");
		v1.add("Meena");

		System.out.println(v1);

		// using iterator

		Iterator<String> i2 = v1.iterator();
		System.out.println("Forward Iteration using Iterator:");
		while (i2.hasNext()) {
			System.out.println(i2.next());
		}
		// using listeterator
		ListIterator<String> i3 = v1.listIterator();
		System.out.println("Forward Iteration using listIterator:");

		while (i3.hasNext()) {
			System.out.println(i3.next());
		}
		System.out.println("Backword Iteration using listIterator:");

		while (i3.hasPrevious()) {
			System.out.println(i3.previous());
		}

		// Enumeration
		Enumeration<String> e1 = v1.elements();
		System.out.println("Forward Iteration using Enumeration:");
		while (e1.hasMoreElements()) {
			System.out.println(e1.nextElement());
		}

	}

}
