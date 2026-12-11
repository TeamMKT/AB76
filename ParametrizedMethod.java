package javaBasics;
/*
 * "/*Method Overloading:
 			"Developing multiple methdods with the same name but varition in the argument 
 			list is called as Method Overloading.
We can overload both static as well as non static methods"					
 */
public class ParametrizedMethod 
{
	static void add(int b,int a)//local variable
	{
		int sum=	a+b;
		System.out.println(sum);
	}
	static void add(int a,double b)//local variable
	{
		double sum=	a+b;
		System.out.println(sum);
	}
	static void add(double a,int b)//local variable
	{
		double sum=	a+b;
		System.out.println(sum);
	}
	 void add()
	{
		int a=110;//local variable
		int b=20;//local variable
		int sum=	a+b;//local variable
		System.out.println(sum);
	}
	 void add(double a,double b)//local variable
	{
		double sum=	a+b;//local variable
		System.out.println(sum);
	}
	public static void main(String[] args) 
	{
		ParametrizedMethod p1=new ParametrizedMethod();////local variable
		p1.add();//this is the way to access non static method inside static
		add(10,20);
		add(10,9.876);
		p1.add(2.3,6.6);//this is the way to access non static method inside static
	}
}
