package module2;

import java.util.Scanner;
import java.util.InputMismatchException;
public class ScannerProgram 
{
	public static void main(String[] args) 
	{
		Scanner s1=new Scanner(System.in);
	System.out.println("Please enter the value of A:");	
	int a=	s1.nextInt();
	System.out.println("Please enter the value of B:");	
	int b=s1.nextInt();
	
	int sum=a+b;
	System.out.println("The sum of the 2 number:");
	System.out.println(sum);
		s1.close();
	}
}
