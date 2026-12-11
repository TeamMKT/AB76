package javaBasics;
public class GlobalVariable4 
{
	static int b=100;
	static int a=100;//global variable
	
	int f=10;//instance variable
	int h=20;//instance variable
	void add()
	{
		int sum=f+h;//local variable
		System.out.println(sum);
		
		
		int d=a+b;
		System.out.println(d);
		
	}
	static void modify()
	{
		GlobalVariable4 h1=new GlobalVariable4();
		int c=h1.f+h1.h;
		System.out.println(c);
	}
	public static void main(String[] args) 
	{
	int a=50;//local variable
	//int b=90;
	System.out.println(a);//here u r accessing local 
	
	System.out.println(GlobalVariable4.a);//here u r accessing Global variable
	System.out.println(b);
	}
}
