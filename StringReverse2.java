package module2;
public class StringReverse2 
{
	public static void main(String[] args) 
	{
		String input="madam";
		String reverse="";
		
for(int i=input.length()-1;i>=0;i--)
{
	char c1=	input.charAt(i);
	reverse=reverse+c1;
	/*i=3,c1=o,reverse=o
	 * i=2,c1=t,reverse=o+t=ot
	 * i=1,c1=u,reverse=ot+u=otu
	 * i=0,c1=a,reverse=otu+a=otua
	 */	
}
System.out.println("Input String is->"+input);
System.out.println("Output String is->"+reverse);

if(input.equals(reverse))
{
	System.out.println("Palindrome");
}
else
{
	System.out.println("No its not a palindrome");
}


	}
}
