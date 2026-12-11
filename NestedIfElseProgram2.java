package javaBasics;

public class NestedIfElseProgram2 
{
	public static void main(String[] args) 
	{
		System.out.println("Start");

		int a=100;//3. Local variables can not be distinguish between static and non sttaic			
		int b=200;//3. Local variables can not be distinguish between static and non sttaic			
		int c=90;//3. Local variables can not be distinguish between static and non sttaic			
		int d=70;//3. Local variables can not be distinguish between static and non sttaic			
		if(a==100)
		{
			if(b>=200)
			{
				System.out.println("Statement 1");
			}
			if(c>=90)
			{
				System.out.println("Statement 2");
			}if(d>=80)
			{
				System.out.println("Statement 3");
			}
			if((a+b)>=70)
			{
				System.out.println("Statement 4");
			}
			
		}
		else
		{
			System.out.println("Statement 5");
		}

		
		
	}
}
