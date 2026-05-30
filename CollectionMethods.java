package datatypes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Collection<Integer> c1 = new ArrayList<Integer>();
		c1.add(456);
		c1.add(126);
		c1.add(768);
		c1.add(698);
		c1.add(1234);
		System.out.println(c1);

		Collection<Integer> c2 = new ArrayList<Integer>();
		c2.add(156);
		c2.add(526);
		c2.add(888);
		c2.add(898);
		c2.add(9234);
		System.out.println(c2);

		System.out.println("Iterating Coolection:");
		Iterator<Integer> a=c2.iterator();
		while(a.hasNext())
		{
			System.out.println(+a.next());
		}
		c1.addAll(c2);
		System.out.println(c1);
//		 c1.clear();
//		 System.out.println(c1);
		System.out.println("is Array contain value:" + c1.contains(11));
		boolean b = c1.containsAll(c2);
		System.out.println(b);
		System.out.println(c1.equals(c2));

		System.out.println(c1.isEmpty());
		
		c1.remove("Remove 456 element :" + 456);
		System.out.println(c1);

		c1.removeAll(c2);
		System.out.println(c1);

		System.out.println("size of array:" + c1.size());

	}

}
