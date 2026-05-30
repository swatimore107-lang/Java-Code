package datatypes;

import java.util.Date;

public class TimeCurrentPastFuture {

	public static void main(String[] args) {
		
		
		//for current date and time
		 Date d1=new Date();
         System.out.println(d1.getTime());
         
        Date d2=new Date(d1.getTime());
        System.out.println(d2);

      //for future date and time

        Date d3=new Date(d1.getTime()+(1000*60*60*24*5));
        System.out.println(d3); 
        
      //for past date and time
        Date d4=new Date(d1.getTime()-(1000*60*60*24*5));
        System.out.println(d4); 
	}

}

