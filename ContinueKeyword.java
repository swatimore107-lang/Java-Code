package datatypes;

public class ContinueKeyword
{

	public static void main(String[] args)
	{
		System.out.println("continue print  all but ignore 3 only");
		for(int i=0; i<5; i++)
		{
			if (i==3)
			{
				continue;
			}
			
			System.out.println(i);
		}

	}

}
