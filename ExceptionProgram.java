package module2;
public class ExceptionProgram 
{
	public static void main(String[] args) 
	{
	try {
		int a=1/0;
		System.out.println(a);
	}
	catch(Exception a1)
	{
		System.out.println("Handled Exception");
	}
	finally
	{
		System.out.println("I will alwasy execute to perfrom any common task");
	}
		
		
	}
}
