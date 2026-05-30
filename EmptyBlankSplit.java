package datatypes;

import java.util.Arrays;
import java.util.Date;

public class EmptyBlankSplit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s1="1 ";
        boolean b1=s1.isEmpty();
        //if length=0
        boolean b2=s1.isBlank();
        //if length=0 or if it only consist of space or tabs
        System.out.println(b1);
        System.out.println(b2);
        

        
        //split 

        String d="10 March 2026 20 53 46";
                String [] dateformat=d.split(" ");
                System.out.println(Arrays.toString(dateformat));

        String a="Automation Testing manual testing";
        String [] auto=a.split(" ");
        System.out.println(Arrays.toString(auto));
        
}
	}


