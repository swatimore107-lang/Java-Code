package datatypes;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> anml = new ArrayList<>();

		anml.add("Tiger");
		anml.add("Lion");
		anml.add("Horse");
		anml.add("Monkey");
		anml.add("Dog");
		System.out.println(anml);

		ListIterator<String> s = anml.listIterator();

		System.out.println("forword Direction:");
		while (s.hasNext()) {

			String animal = s.next();
			System.out.println(animal);

			if (animal.equals("Dog")) {
				s.set("Cat");
				System.out.println("Aterset method dog replace to cat: "+anml);
			}
		}

		System.out.println("Backword Direction:");
		while (s.hasPrevious())
		{
			String aml = s.previous();
			System.out.println(aml);

			if (aml.equals("Lion")) {
				s.remove();
			}
		}
		System.out.println("After  remove method lion is remove"+anml);

	}
}
