package datatypes;

import java.util.Arrays;

public class Define2ArraysUsingForLoop {

	public static void main(String[] args) {
		
        int[] rollno=new int[4];
        rollno[0]=45;
        rollno[1]=100;
        rollno[2]=40;
        rollno[3]=90;

        
        String[] name=new String[4];
        name[0]="Akshay";
        name[1]="Pavan";
        name[2]="Sonali";
        name[3]="Deepika";

        
		
		for(int i=0,j=0; i<rollno.length; i++,j++)
		{
		   System.out.println("Roll no: " + rollno[i]  + ", Name: " +name[j] );
		   
		   
		}
	}

}
