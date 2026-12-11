package javaBasics;
public class AdditionProgram 
{
	static void add()
	{
		int a=100;//declaration and initilization
		int b=20;
		a=30;//updating the value of the local variable
		int sum=	a+b;
		System.out.println(sum);
		
	}
	static void sub()
	{
		int a=100;//declaration and initilization
		int b=20;
		int c=	a-b;
		System.out.println(c);
		
	}
	static void mul()
	{
		int a=100;//declaration and initilization
		int b=20;
		int c=	a*b;
		System.out.println(c);
		
	}
	static void div()
	{
		int a=100;//declaration and initilization
		int b=20;
		int c=	a/b;
		System.out.println(c);
		
	}
	public static void main(String[] args) 
	{
		add();
		sub();
		mul();
		div();
	}
}
