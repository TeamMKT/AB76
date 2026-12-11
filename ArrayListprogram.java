package module2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayListprogram 
{
	public static void main(String[] args) 
	{
		
		ArrayList<Integer> a7=new ArrayList<Integer>(Arrays.asList(10,20,70,54,44));

		
		ArrayList<Integer> a6=new ArrayList<Integer>();
		a6.add(123);
		a6.add(344);
		a6.add(311);
		a6.add(311);
		a6.add(311);
		a6.add(311);
		a6.add(311);
		a6.add(311);

		a6.add(909);
		a6.add(765);
		
		System.out.println(a6);
		
		Collections.sort(a6);
		System.out.println("After Sorting->"+a6);

		
		Collections.reverse(a6);
		
		System.out.println("After Sorting Descending->"+a6);

		Integer i4=	Collections.max(a6);
		System.out.println(i4);
		
		Integer i5=	Collections.min(a6);
		System.out.println(i5);
		
		int count=	Collections.frequency(a6, 311);
		System.out.println(count);
		
		ArrayList<Object> a1=new ArrayList<Object>();
		a1.add("Ram");
		a1.add('X');
		a1.add(true);
		a1.add(198);
		a1.add(56.7);
		
		System.out.println(a1);
		/*Indexing
		 * Order of insertion
		 * 
		 * 
		 * 
		 */
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("Ram");
		a2.add("Pallavi");
		a2.add("Smita");
		a2.add("Smruthi");
		a2.add("Faisal");
		
		System.out.println(a2);
		
		a2.add(1, "Jayraj");
		
		ArrayList<String> a3=new ArrayList<String>();
		a3.add("Abhinav");
		a3.add("Manish");
		a3.add("Sanku");
		System.out.println(a3);
		
		//a2.addAll(a3);
		a2.addAll(1, a3);
		System.out.println(a2);
		
		
		boolean b3=	a2.containsAll(a3);
		System.out.println(b3);
	}
}
