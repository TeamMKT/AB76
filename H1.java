package module2;
class H3
{
	H3()
	{
		System.out.println("6");

	}
	H3(int a,double b)
	{
		this();
		System.out.println("5");
	}
}
class H2 extends H3
{
	H2()
	{
		this('C');
		System.out.println("4");
	}
	H2(char a)
	{
		super(100,9.8);
		System.out.println("3");

	}
}
public class H1 extends H2
{
	H1()
	{
		this("MKT");
		System.out.println("1");
	}
	H1(String a)
	{
		super();
		System.out.println("2");
	}
	public static void main(String[] args) 
	{
		new H1();
	}
}
