package module2;

import java.util.Scanner;

public class CircumferanceOfACircle 
{
	public static void main(String[] args) 
	{
		//2*pi*r
		Scanner s1=new Scanner(System.in);
		System.out.println("Please eneter the value of R:");
		double radius=	s1.nextDouble();
		
		double circumfernace=2*Math.PI*radius;
		System.out.println(circumfernace);
		s1.close();
	}
}
