package module2;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

//copy the array
public class ArrayProblem2 
{
	public static void main(String[] args) 
	{
		try {
		Scanner s1=new Scanner(System.in);
		System.out.println("Please enter the size of the Array:");
		int [] sectionA=new int[s1.nextInt()];
		
		sectionA[0]=32;
		sectionA[1]=24;
		sectionA[2]=22;
		sectionA[3]=29;
		sectionA[4]=33;
		
		int [] sectionB=new int[5];
for(int i=0;i<sectionA.length;i++)
{
		sectionB[i]	=sectionA[i];
		
}
	System.out.println("This is my Input Array-> "+Arrays.toString(sectionA));

	System.out.println("This is my output Array-> "+Arrays.toString(sectionB));
		}
		catch(Exception a1)
		{
			System.out.println("handling Exception 1");
		}
	
	}
}
