package module2;
import java.util.Scanner;;
public class ReturnKeyword 
{
	static int add()          //Math.random    ->double  Scanner->nextINt    int
	{
		int a=100;
		int b=200;
		int sum=a+b;
		return sum;
		
	}
	public static void main(String[] args) 
	{
		System.out.println(add());
	}
}
