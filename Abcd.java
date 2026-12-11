package module2;
//Based on Service Level Agreement between the 2 companies
abstract class J //abstarct class
{
	abstract void subtract();//abstarct mehods
	static void method4()//concrete methods
	{
		System.out.println("Exposing my logic");
	}
}
abstract class K extends J //abstarct class
{
	abstract void add();//abstract methods
}
public class Abcd extends K //Concrete class
{
	public static void main(String[] args) //CM
	{
		
	}	
	void add() //CM
	{
		System.out.println("Real Logic 1");
	}

	void subtract() //CM
	{
		System.out.println("Real Logic 2");
	}
}
