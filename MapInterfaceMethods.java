package datatypes;

import java.util.HashMap;
import java.util.Map;

public class MapInterfaceMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Map<Integer,String> m1=new HashMap<Integer,String>();
         m1.put(1234, "Abc");//add
         m1.put(2345, "Bcd");
         m1.put(3456, "Cde");
         m1.put(4567, "Def");
         m1.put(5678, "Efg");
         System.out.println(m1);
         
         Map<Integer,String> m2=new HashMap<Integer,String>();
         m2.put(6789, "Fgh");
         m2.put(7890, "Ghi");
         m2.put(8901, "Hij");
         m2.put(9012, "Ijk");
         m2.put(1123, "Jkl");
         System.out.println(m2);
         
         boolean hash=  m1.equals(m2);
         System.out.println("Is m1 equals to m2:"+hash);
         m1.putAll(m2);//addall
         System.out.println(m1);

         System.out.println(m1.containsKey(4567));
         System.out.println("Size:"+m1.size());
//         
//         m1.replace(5678, "Tru");
//         System.out.println("Replace value of 5678key:"+m1);
//         
//         m2.replace(6789, "Fgh", "Vwz");
//         System.out.println("Replace 0123 keys value to old to new:"+m2);
//         
//         System.out.println(m2.isEmpty());
//         m2.clear();
//         System.out.println(m2);
//         
//         
	}

}
