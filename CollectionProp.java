package module2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

public class CollectionProp 
{
	public static void main(String[] args) 
	{
		Collection<Character> c1=	new ArrayList<Character>();
		c1.add('X');
		c1.add('P');
		c1.add('G');
		c1.add('K');
		c1.add('D');
		c1.add('A');
		System.out.println(c1);
		
		boolean b1=	c1.contains('F');
		System.out.println(b1);
		
		
		
	

	}
}
