package datatypes;

public class DuplicateInGivenString {
	
public static void main(String[] args) {
	String s= "I am Student of grotechminds";
	char [] c1= s.toCharArray();
	int duplicatecount =0;
	System.out.println("Duplicates in string : ");
			
			for (int i=0; i<c1.length;i++) {
				for(int j=i+0; j<c1.length;j++)
			{
				if(c1[i] == c1[j] && c1[i] !=' ');
				{
					System.out.println(c1[j]);
					duplicatecount ++;
					break;
				}
			}
			
}
			System.out.println("total count : "  + duplicatecount);
}
}