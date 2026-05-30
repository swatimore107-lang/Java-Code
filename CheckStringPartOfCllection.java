package datatypes;

import java.util.ArrayList;
import java.util.Iterator;

public class CheckStringPartOfCllection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> al = new ArrayList<String>();
		al.add("Car");
		al.add("Bike");
		al.add("Cycle");
		al.add("Truck");
		al.add("Airoplane");
		al.add("Ship");
		al.add("Boat");
		System.out.println(al);

		Iterator<String> s = al.iterator();
		while (s.hasNext()) {

			String sd = s.next();

			if (sd.equals("Cycle"))
				System.out.println(" Cycle String is part ofArraylist");
			   
		}

	}
}
