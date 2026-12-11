package module2;

public class StringFunction3 
{
	
	public static void main(String[] args) 
	{
		String a="School";//String Pool Area
		String b="School";//String Pool Area
		//Memory Efficient
		//Duplicate School are Present it will occupy only for 1
		String c=new String("School");//heap Memory
		String d=new String("School");//heap Memory
		//Not a Memory Efficient
		//Duplicate School are Present it will occupy space for both
		
		
		boolean b1=		a.equals(c);
	System.out.println(b1);
	boolean b2=	a.equals(b);
	System.out.println(b2);
	
	
			System.out.println(a==b);//address
			System.out.println(a==c);//address

	}
}
