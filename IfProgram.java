package javaBasics;
public class IfProgram 
{
	public static void main(String[] args) 
	{
		int a=100;
		int b=200;
		if(!(a>b  || b==200 ))//false || true=true=false
		{
			System.out.println("Hello");
		}
		int c=300;
		if(!(c>a  && b==(a+c) ))//true && false=false=true
		{
			System.out.println("Statemenet 2");
		}
		
		if(!((a>b  || b==200) || c==300))//(false ||true) || true=true || true=true=false
		{
			System.out.println("Statement 3");
		}
		
		
		
		/*if syntax:
		if(condition)
		{
			
		}
		*/
	}
}
