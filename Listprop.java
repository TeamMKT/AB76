package module2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Listprop 
{
	public static void main(String[] args) 
	{
			
		List<Integer> l1=	new ArrayList<Integer>();
		l1.add(987);
		l1.add(234);
		l1.add(345);
		l1.add(888);
		l1.add(456);
		l1.add(444);
		l1.add(453);
System.out.println(l1);

/*indexing
 * Order of insertion
 * Duplicates
 * null
 * hetro
 * dynamic
 * iterator
 * listitera
 * enumercation
 * 
 * 
 */

				Set<Integer> s1=	new HashSet<Integer>();
				s1.add(87);
				s1.add(87);

				s1.add(24);
				s1.add(456);
				s1.add(455);
				s1.add(978);
System.out.println(s1);


			Iterator<Integer> i1=	s1.iterator();
			while(i1.hasNext())
			{
				System.out.println(i1.next());
			}
			

/*indexing-no,hashcode
 * Order of insertion-no
 * Duplicates-no
 * null-yes only 1
 * hetro
 * dynamic
 * iterator-true
 * listitera-no
 * enumercation-no
 * 
 * 
 */




		
	}
}
