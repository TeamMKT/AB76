package javaBasics;

public class NonStaticMethod 
{
	void add()
	{
		System.out.println("My 1st non static method");
	}
	static void subtract()
	{
		System.out.println("This is my static method");
	}
	public static void main(String[] args) 
	{
			subtract();//accessing static method bby its name
			/*How to acccess non static method inside sttatic method
			 * By Object Creation
			 * 
			 * Syntax:
			 * ClassName referanceVariable=new ClassName();
			 * referanceVariable.nonstaticMethod();
			 */
			NonStaticMethod n1=new NonStaticMethod();
			n1.add();//accessing non static method by object creation
			
	}
	
}
