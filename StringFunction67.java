package module2;

import java.util.Arrays;

public class StringFunction67 
{
	public static void main(String[] args) 
	{
		String a="My name is Mohan";
		String [] s1=		a.split(" ");
	
		System.out.println(Arrays.toString(s1));
		
		
		char [] c1=	a.toCharArray();
		System.out.println(Arrays.toString(c1));
	
		String [] s2=	a.split(" ", 3);
	
		System.out.println(Arrays.toString(s2));

	}
}
