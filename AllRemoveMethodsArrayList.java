package datatypes;

import java.util.ArrayList;

public class AllRemoveMethodsArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> a1 = new ArrayList<String>();
		a1.add("Swati");
		a1.add("Shweta");
		a1.add("Payal");
		a1.add("Mother");
		a1.add("Father");

		System.out.println(a1);

		a1.remove(String.valueOf("Shweta"));// remove element
		System.out.println("AfterRemoving value of string element " + a1);

		a1.removeIf(a -> a.startsWith("S"));
		System.out.println(a1);// returns all the elemnent donot start with S

		String s = a1.remove(2);// returns remove element
		System.out.println("After Removing index 2 value:" + s);

		String s1 = a1.removeFirst();// remove all &returns first element
		System.out.println("Returns First element: " + s1);

		String s3 = a1.removeLast();
		System.out.println("Returns last element: " + s3);

		a1.removeAll(a1);
		System.out.println(a1);// remove all the values

	}

}
