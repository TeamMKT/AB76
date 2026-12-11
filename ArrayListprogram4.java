package module2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListprogram4 
{
	public static void main(String[] args) 
	{
	ArrayList<String> a2=new ArrayList<String>();
		a2.add("Ram");
		a2.add("Pallavi");
		a2.add("Smita");
		a2.add("Smruthi");
		a2.add("Faisal");
		a2.add("Manish");

		System.out.println(a2);
/*		System.out.println("Lets start iteration:");
		for(int i=0;i<a2.size();i++)
		{
		System.out.println(a2.get(i));
		}
	*/	
		Iterator<String> i2=	a2.iterator();
		
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		
		/*This topic is applicable to the entire Collection
		 * hasnext->boolean,next->String and remove
		 * Iterator can do only forward iteration
		 * 
		 */
		
		ListIterator<String> i3=	a2.listIterator();
		System.out.println("Forward Iteration using ListIterator:");
		while(i3.hasNext())
		{
			System.out.println(i3.next());
		}
		System.out.println("Backword Iteration using ListIterator:");

		while(i3.hasPrevious())
		{
			System.out.println(i3.previous());
		}
		
		/*
		 * Thi is only applicable to the list and its classes
		 * 		 * Iterator can do both forward and backwprd iteratiion

		 * 		 * hasnext->boolean,hasprevious->boolean,previous->Object,next->Object, remove and set

		 */
	}
}
