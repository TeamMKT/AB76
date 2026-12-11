package module2;

public class A1 extends B1
{
	static void method1()
	{
		System.out.println("method 1");
	}
	public static void main(String[] args) 
	{
		method1();
		method2();
		method3();
		A1 a1=new A1();
		a1.method4();
		a1.method5();

	}
}
