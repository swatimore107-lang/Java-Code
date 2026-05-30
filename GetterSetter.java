package datatypes;


class sensitiveinfo {

	
	private int  adharno=1089;
	//private int panno=26540;
    
	public int getadharno()
	{
		return adharno;
	}
	public void setadharno(int adharno)
	{
		this.adharno=adharno;
	}
}
public class GetterSetter {	
	
	
public static void main(String[] args) 
    {
		
	sensitiveinfo si=new sensitiveinfo();
	si.setadharno(5689);
	System.out.println(si.getadharno());
	
	}
    		
    		
			
}
