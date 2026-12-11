package module2;

public class UpcastIngDowncasting 
{
	static void add()
	{
		
	}
	public static void main(String[] args) 
	{
			
		Object o1=	new UpcastIngDowncasting();//upcasting
		
		//Object yes
		//UpcastIngDowncasting->No
		UpcastIngDowncasting u1=(UpcastIngDowncasting)	o1;//downcasting explicitely
		//UpcastIngDowncasting-yes
		//Object-yes
		
		
	}
}
