package datatypes;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetInterfaceMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  Set<String> fruits= new HashSet<String>();
		  //not follow  indexing
		  fruits.add("Mango");       
		  fruits.add("Banana");       
		  fruits.add("Pinaple");
		  fruits.add(null);  // stroe only 1 null value
		  fruits.add("Orrange");
		  fruits.add("Watermelon"); // cannot store  duplicate
		  fruits.add("Watermelon");
		  fruits.add("Grapes");
		  fruits.add(null);
          System.out.println(fruits);
          
          System.out.println(fruits.isEmpty());
          
          System.out.println("Size of set"+fruits.size());
          
          fruits.remove("Grapes");
          System.out.println("Remove elemnt grapes:"+fruits);
          
          System.out.println("Iterating set:");
          Iterator<String> is= fruits.iterator();
          while(is.hasNext())
          {
        	  System.out.println(is.next());
          }
          
          
	}

}
