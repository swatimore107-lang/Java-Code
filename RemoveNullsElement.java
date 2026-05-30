package datatypes;

import java.util.ArrayList;
import java.util.Iterator;

public class RemoveNullsElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Double>a1=new ArrayList<>();
        a1.add(89.80);
        a1.add(10.20);
        a1.add(null);
        a1.add(23.50);
        a1.add(39.70);
        a1.add(null);
        a1.add(null);
        a1.add(67.543);
        a1.add(null);
        System.out.println(a1);
        
        Iterator<Double>s1=a1.iterator();
        while(s1.hasNext())
        {
                if(s1.next()==null)
                {
                        s1.remove();
                }
        }
        System.out.println(" Removing all null :"+a1);
        
	}

}
