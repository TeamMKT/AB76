package javaBasics;

public class SwitchCase 
{
	public static void main(String[] args) 
	{
		
		switch(3)//
		{
		case 1: System.out.println("Launch Google Chrome");
			
				break;
		case 2:System.out.println("Launch firefox ");
				break;
			
		case 3:System.out.println("Launch IE");
				break;
			
		case 4:System.out.println("Launch Safari");
				break;
		//it can have any number of cases	
		
		default:	
			System.out.println("Your selection is wrong please Enter only 1 or 2 or 3 or 4");
		
		
		
		}
		
		
	}
}
