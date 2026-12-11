package javaBasics;
public class AdditionProgram2 
{
	static int c=100;//global variable
	static int d=200;//global variable
	
	
	static void add()//brother
	{
		
		int sum=	c+d;;
		System.out.println(sum);	
	}
	static void sub()//sister
	{
		
		int e=	c-d;
		System.out.println(e);	
	}
	public static void main(String[] args) 
	{
		add();
		sub();

	}
}
