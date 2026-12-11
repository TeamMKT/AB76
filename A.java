package module2;
class B
{
	static void method1()
	{
		System.out.println("Parent Class Prop");
	}
}
public class A extends B
{
	static void method2()
	{
		System.out.println("Child Class Prop");
	}
	public static void main(String[] args) 
	{
		method1();
		method2();
	}
}
