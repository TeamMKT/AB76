package module2;

import java.util.Arrays;

public class Arrayproblem1 
{
	public static void main(String[] args) 
	{
		int [] age=new int[5];
		age[0]=32;
		age[1]=24;
		age[2]=22;
		age[3]=29;
		age[4]=33;
		char [] c1=new char[5];
		c1[0]='X';
		c1[1]='S';
		c1[2]='Q';
		c1[3]='H';
		c1[4]='P';

		System.out.println(Arrays.toString(age));
		
		for(int i=0;i<age.length;i++)
		{
			System.out.println("Age of the student whose index is-> "+i +" is-> "   +age[i]);
			System.out.println(c1[i]);

		}
		
		
	}
	
}
