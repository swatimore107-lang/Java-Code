package datatypes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RemoveDulpicatesInCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> a1=new ArrayList<>();
		a1.add(213);
		a1.add(3459);
		a1.add(213);
		a1.add(4586);
		a1.add(213);
		a1.add(9876);
		a1.add(213);
		System.out.println(a1);
		
		Set<Integer> rd= new HashSet<>(a1);

		System.out.println(rd);
	}

}
