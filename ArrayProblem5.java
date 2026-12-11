package module2;
import java.util.Arrays;
//Copy the array in reverse order
public class ArrayProblem5 
{
	public static void main(String[] args) 
	{
		double [] sectionA=new double[5];
		sectionA[0]=4;
		sectionA[1]=5;
		sectionA[2]=5;
		sectionA[3]=6;
		sectionA[4]=7;
		
		
		double [] sectionB=new double[5];
		sectionB[0]=4;
		sectionB[1]=90;
		sectionB[2]=5;
		sectionB[3]=6;
		sectionB[4]=7;
		
		
		
		boolean b1=	Arrays.equals(sectionA,sectionB);
		/*
		 * 		if(b1==true)
		 * 		if(Arrays.equals(sectionA,sectionB))
				if(Arrays.equals(sectionA,sectionB==true)
				if(b1)
		 * 
		 */
		if(b1)
		{
			System.out.println("The 2 given Array are equals");
		}
		else
		{
			System.out.println("The 2 given Array are not equals");
		}
		
	}
}
