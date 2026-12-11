package module2;
public class SIb_programs 
{
	static           //SIB
	{
		System.out.println("SIB 1 ");
	}
	static           //SIB
	{
		System.out.println("SIB 2");
	}
	static           //SIB
	{
		System.out.println("SIB 3");
	}
	
	{              //IIb
		System.out.println("IIB 1");
	}
	{              //IIb
		System.out.println("IIB 2");
	}
	SIb_programs()        //Constructors
	{
		System.out.println("Constructors 1");
	}
	SIb_programs(int a,int b)        //Constructors
	{
		System.out.println("Constructors 2");
	}
	public static void main(String[] args) //Main Method
	{
		System.out.println("Main method");
		SIb_programs s1=new SIb_programs();
		SIb_programs s2=new SIb_programs(10,20);

	}
}
