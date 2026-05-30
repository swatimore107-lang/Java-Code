package datatypes;

import java.util.ArrayList;

public class ArrayListSizeGetContains {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Double> a1 = new ArrayList<Double>();
		a1.add(10.10);
		a1.add(20.20);
		a1.add(30.30);
		a1.add(40.40);
		a1.add(50.50);
		System.out.println(a1);
		
		ArrayList<Double> a2 = new ArrayList<Double>();
		a2.add(60.0);
		a2.add(0.20);
		a2.add(30.30);
		a2.add(80.40);
		a2.add(50.30);
		System.out.println(a2);
		
		
		int i=a1.size();
		System.out.println("Size of array list : " +i);
		
		Double d=a1.get(4);
		System.out.println("Get element of index 4 in array:" +d);
		Double d1 =a1.getFirst();// print 1st element
		System.out.println("Print 1st Element :" +d1);
		Double d2 =a1.getFirst();// print last element
		System.out.println("Print last Element :" +d2);
		
		Boolean b=a1.contains(20.20);
		System.out.println(b);
		
		a1.addAll(a2);
		System.out.println(a1);
		 Boolean b3=a1.addAll(a2);
		System.out.println(b3);
	
		Boolean b2=a1.containsAll(a2);
		System.out.println(b2);
		
		
		
	}

}
