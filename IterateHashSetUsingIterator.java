package datatypes;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class IterateHashSetUsingIterator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		Set<Integer> hs=new HashSet<Integer>();
		hs.add(4567);
		hs.add(null);
		hs.add(4592);
		hs.add(null);
		hs.add(3210);
		hs.add(4567);
		hs.add(4567);
		System.out.println(hs);
		
		Iterator <Integer> si= hs.iterator();
		
		while(si.hasNext())
		{
			System.out.println(si.next());
			
			
			
		}
	}

}
