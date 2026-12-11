package module2;

public class StringFunction2 
{
	public static void main(String[] args) 
	{
		String a="https://www.google.com";
		boolean b1=a.contains("google");
		System.out.println(b1);
		
		//check if your strings starts with http
		boolean b2=	a.matches("http(.*)");
		System.out.println(b2);
		
		//check if your strings ends  with com
		
		
		boolean b3=	a.matches("(.*)com");
		System.out.println(b3);
		
		/*
		 * select *
from emp1
where ENAME like '%S'
		 * 
		 */
		
	}
}
