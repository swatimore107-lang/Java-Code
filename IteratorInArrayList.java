package datatypes;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorInArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	ArrayList<String> car= new ArrayList<>();
	
	car.add("Nexon");
	car.add("Punch");
	car.add("Kia");
	car.add("Wagnor");
	car.add("Alto");
	System.out.println(car);
	
	
	
	   Iterator<String> I2=car.iterator();
       
       while(I2.hasNext())
       {
               System.out.println(I2.next());
       }
	
	}

}
