package module2;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListProgram22 {
public static void main(String[] args) {
	ArrayList<Integer> a6=new ArrayList<Integer>();
	a6.add(123);
	a6.add(344);
	a6.add(311);
	a6.add(null);
	a6.add(null);
	a6.add(909);
	a6.add(765);
	a6.add(null);
	System.out.println(a6);
	
	
	Iterator<Integer> i6=	a6.iterator();
	while(i6.hasNext())
	{
		
		if(i6.next()==null)
		{
			i6.remove();
		}
		
	}
	
	System.out.println(a6);

	
}
}
