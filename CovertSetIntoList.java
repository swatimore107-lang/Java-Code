package datatypes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CovertSetIntoList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Set<Integer> s1=new HashSet<Integer>();
		s1.add(4567);
		s1.add(null);
		s1.add(4592);
		s1.add(null);
		s1.add(3210);
		s1.add(4567);
		s1.add(4567);
		
		System.out.println(s1);
		
		List<Integer> s2= new ArrayList<>(s1);
		System.out.println(s2);
		
		
		
	}

}
