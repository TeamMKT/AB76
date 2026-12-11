package module2;
class J4
{
	J4()
	{
		System.out.println("Cons 1");

	}
}
class J3 extends J4
{
		J3(String a,char c)
		{
	//		super();//nOt required
			System.out.println("Grand Parent Class Cons");

		}
}
class J2 extends J3
{
	J2(int a)
	{
		super("Aman",'C');
		System.out.println("Parent Class Cons");
	}
}
public class J1 extends J2
{
	J1()
	{
		super(100);//no need to write it or you can write it also
		System.out.println("Child Class Cons");
	}	
	public static void main(String[] args) 
	{
		new J1();
		J2 j2=new J1();
		
		
	}
}
/*
Super Calling Statement:
SCS is useful in calling the parent class cons from the child class cons.
SCS should always be written in the 1st line in the given constructor.
It cannot be wriiten in 2nd line or 3ord line(CTE)
Depends on what cons u r calling even SCS has to be called in non parameterized way and in parametrized way.


*/