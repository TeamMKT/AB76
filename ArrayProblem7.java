package module2;
import java.util.Arrays;
//Check if the given String is an Anagram
public class ArrayProblem7 
{
	public static void main(String[] args) 
	{
		
		String input1="act"; 
		String input2="cat";

		if(input1.length()!=input2.length())
		{
			System.out.println("These 2 Strings can never be Anagram");
		}
		else
		{
		/* 1. String doesnt have sort->but array have
		 * Convert the String into array
		 * 2. sort them   saw-> a s w   was-> a s w
		 * 3. compare them
		 * 4. if equals->they are anagram
		 */
		
		//step 1:
		
		char [] c1=	input1.toCharArray();//[s,a,w]
		
		char [] c2=	input2.toCharArray();//[w,a,s]
		
		//step 2:
		Arrays.sort(c1);
		Arrays.sort(c2);

		
		//step 3:
		
		if(Arrays.equals(c1, c2))
		{
			System.out.println("They are Anagram");
		}
		else
		{
			System.out.println("They are Not Anagram");

		}
		}

		
		
		
		
	}
}
