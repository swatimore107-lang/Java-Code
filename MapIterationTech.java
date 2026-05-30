package datatypes;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapIterationTech {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	     Map<String,Integer> m1=new HashMap<String,Integer>();
         m1.put("Student1", 11);
         m1.put("Student2", 22);
         m1.put("Student3", 33);
         m1.put("Student4", 44);
         m1.put("Student5", 55);
         System.out.println(m1);
         
         
       //iterate all the keys only
         Set<String> s1= m1.keySet();
         System.out.println(s1);
       //iterate only the values
         Collection<Integer> c1=m1.values();
         System.out.println(c1);
       //can itertae both pair of values 
         Set<Entry<String,Integer>> kv=m1.entrySet();
         System.out.println(kv);
         
         
         System.out.println("Iterating all keys using KeySet:");
         for( String kset:m1.keySet())
         {
                 System.out.println(kset);
         }
         
         System.out.println("Iterating all vaules using Values:");
         for(Integer iv:m1.values())
         {
                 System.out.println(iv);
         }
         
         System.out.println("Iterating all Key:Value Pair using EntrySet:");
         for(Entry<String,Integer> pair :m1.entrySet())
         {
                 System.out.println(pair);
         }
	}

}
