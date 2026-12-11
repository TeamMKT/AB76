package module2;

import java.util.Arrays;

public class Arrayprogram
{
	public static void main(String[] args) 
	{
		int rollno[]=new int[4];
		rollno[0]=30;
		rollno[1]=65;
		rollno[2]=31;
		rollno[3]=87;

		System.out.println(Arrays.toString(rollno));
		
		
		String []name=new String[4];
		name[0]="Aman";
		name[1]="Vinay";
		name[2]="Rashmi";
		name[3]="Vinod";

		System.out.println(Arrays.toString(name));
		
		
		char [] c1=new char[4];
		c1[0]='X';
		c1[1]='g';
		c1[2]='h';
		c1[3]='s';
		
		System.out.println(Arrays.toString(c1));

		
	}
}
