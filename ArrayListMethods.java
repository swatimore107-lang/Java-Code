package datatypes;

import java.util.ArrayList;

public class ArrayListMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> a1=new ArrayList<Integer>();
		a1.add(20);
		a1.add(30);
		a1.add(40);
		a1.add(50);
		a1.add(60);
		a1.add(70);
		System.out.println(a1);
		
		ArrayList<Integer> a2=new ArrayList<Integer>();
		a2.add(200);
		a2.add(300);
		a2.add(400);
		a2.add(500);
		a2.add(600);
		a2.add(700);
		System.out.println(a2);
		
		a1.size();
		System.out.println("size of array a1" + a1);
		a1.iterator();
		System.out.println("iterate"+a1);
		
		a1.add(0,90);
		System.out.println(a1);
		a2.addAll(a1);
		System.out.println(a2);
		
		a2.addAll(3, a1);//print 0 to 2 index of a2 then print a1 then print remaining a2 & also a1
		System.out.println(a2);
		boolean b= a1.equals(a2);
		System.out.println(b);
		
		boolean b2=a2.isEmpty();
		System.out.println(b2);
		boolean b3=a1.contains(50);
		System.out.println(" is contain 50 value "+ b3);
		boolean b4=a1.containsAll(a2);
		System.out.println(b4);
		
		a1.remove(2);// remove valu 30 of a1 array
		System.out.println(a1);
		a1.addAll(a2);
		System.out.println(a1);
		a1.removeAll(a2);
		System.out.println(a1);
		a1.clear();
		System.out.println(a1);
		
		
		
		
	}

}
