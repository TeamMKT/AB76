package module2;
import java.util.Arrays;
//Copy the array in reverse order
public class ArrayProblem4 
{
	public static void main(String[] args) 
	{
		double [] sectionA=new double[5];
		sectionA[0]=4;
		sectionA[1]=5;
		sectionA[2]=5;
		sectionA[3]=6;
		sectionA[4]=7;
		double sum=0;
		double average;
		//1st add them
		
		//divide bby total length
	
		
		for(int i=0;i<sectionA.length;i++)
		{
		sum	=sum+sectionA[i];
		/* index 0=>      4=0+4;
		 * index 1=>       9 = 4+5;
		 * index 2=>        14 = 9+5;
		 * 
		 */
		}
		System.out.println(sum);
		average=sum/sectionA.length;
		System.out.println("Average-> "+average);
		
	}
}
