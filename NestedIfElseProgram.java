package javaBasics;

public class NestedIfElseProgram 
{
	public static void main(String[] args) 
	{
		System.out.println("Start");

		int a=100;
		int b=200;
		if(a!=100)
		{
			System.out.println("Statement 1");
			if(b>=200)
			{
				System.out.println("Statement 2");
			}
			else
			{
				System.out.println("Statement 3");
			}
		}
		else
		{
			System.out.println("Statement 4");
		}
		System.out.println("Statement 5");

		
		
	}
}
