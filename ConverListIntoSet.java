package datatypes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConverListIntoSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		List<Integer>li=new ArrayList<>();
        li.add(100);
        li.add(200);
        li.add(4);
        li.add(100);
        li.add(63);
        System.out.println(li);
        
        System.out.println("Coverted list into set :");
        Set<Integer> s1=new HashSet<>(li);
        System.out.println(s1);
	}

}
