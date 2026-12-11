package module2;
interface X3
{
	void f1();
}
interface X2 extends X3
{
	void f2();
	void abx();
}
public class X1 implements X2
{
	public static void main(String[] args) 
	{
		
	}

	public void f1() {
		System.out.println("Reaol Logic 1");
	}

	public void f2() {
		System.out.println("Reaol Logic 2");
	}

	public void abx() {
		System.out.println("Reaol Logic 3");
	}
	
	
	
}
