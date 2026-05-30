package datatypes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListInterfaceProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> listInter = new ArrayList<Integer>();// upcasting
		// indexing
		// maintain the order of insertion
		listInter.add(905);
		listInter.add(788);
		listInter.add(null);// it accepts null
		listInter.add(590);
		listInter.add(103);// accepts duplicates
		listInter.add(103);
		listInter.add(null);
		listInter.add(905);
		listInter.add(000);
		System.out.println(listInter);
		
		Integer a=listInter.get(1);
		System.out.println(a);
		
		System.out.println(listInter.indexOf(103));
		System.out.println(listInter.contains(788));
		System.out.println("Size of  list :"+listInter.size());
		
		System.out.println(listInter.isEmpty());
		
		System.out.println("Reversed List :"+listInter.reversed());
		
		System.out.println("Iterating List:");
		Iterator<Integer> ii=listInter.iterator();
		while(ii.hasNext()) {
		System.out.println(ii.next());
		}
	}

}
