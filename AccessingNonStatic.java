package javaBasics;

public class AccessingNonStatic 
{
	void add()
	{
		System.out.println("My 1st non static method");
	}
	void mul()
	{
		System.out.println("My 2nd non static method");
	}
	static void subtract()
	{
		System.out.println("This is my static method");
	}
	public static void main(String[] args) 
	{
			subtract();//accessing static method bby its name	
			AccessingNonStatic n1=new AccessingNonStatic();
			n1.add();//accessing non static method by object creation
			n1.mul();
			AccessingNonStatic n2=new AccessingNonStatic();
			n2.add();
			n2.mul();
	}
	
}
