package module2;
import java.util.Arrays;
//Copy the array in reverse order
public class ArrayProblem3 
{
	public static void main(String[] args) 
	{
		int [] sectionA=new int[5];//heap memory
		sectionA[0]=32;
		sectionA[1]=24;
		sectionA[2]=22;
		sectionA[3]=29;
		sectionA[4]=33;
		
		
		int [] sectionB=new int[sectionA.length];

	for(int i=0,j=sectionB.length-1;i<sectionA.length;i++,j--)
	{
		sectionB[i]=	sectionA[j];

	/*	sectionB[0]=	sectionA[4];
		sectionB[1]=	sectionA[3];
		sectionB[2]=	sectionA[2];
		sectionB[3]=	sectionA[1];
		sectionB[4]=	sectionA[0];
		*/
	}
	System.out.println("This is my Input Array-> "+Arrays.toString(sectionA));

	System.out.println("This is my output Array-> "+Arrays.toString(sectionB));

	}
}
