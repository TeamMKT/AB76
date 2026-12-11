package javaBasics;
public class GlobalVariable 
{
	static int a=100;//global variable
	static int b=200;//global variable
	
	static void  add()
	{
		int sum=a+b;//Local variable
		System.out.println(sum);
	}
	static void  sub()
	{
		int c=b-a;//Local variable
		System.out.println(c);
	}
	static void  mul()
	{
		int c=b*a;//Local variable
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
		add();
		sub();
		mul();
	}
}
