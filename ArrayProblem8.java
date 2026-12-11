package module2;
import java.util.Arrays;
//In the given Strings find out how many are numeric,alpha, space and special char exists
public class ArrayProblem8 
{
	
	static int countOfAlpha=0;
	static int countOfNumeric=0;
	static int countOfSpace=0;
	static int countOfSpecialchar=0;

	public static void main(String[] args) 
	{
		String input="manish1234 &^%$#";
		
		
		char c1[]=	input.toCharArray();
for(int i=0;i<c1.length;i++)
{
		boolean b1=		Character.isAlphabetic(c1[i]);
		if(b1)
		{
			countOfAlpha++;
		}
		
		boolean b2=		Character.isDigit(c1[i]);
		if(b2)
		{
			countOfNumeric++;
		}
		
		boolean b3=		Character.isWhitespace(c1[i]);
		if(b3)
		{
			countOfSpace++;
		}
		
		countOfSpecialchar=input.length()-(countOfAlpha+countOfNumeric+countOfSpace);
}

System.out.println("Total Count of Alphabets->"+countOfAlpha);
System.out.println("Total Count of Numeric->"+countOfNumeric);
System.out.println("Total Count of space->"+countOfSpace);

System.out.println("Total Count of SpecialChar->"+countOfSpecialchar);



	}
}
