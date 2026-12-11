package module2;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.sun.tools.javac.comp.Enter;

public class MapProp2 
{
	public static void main(String[] args) 
	{
		Map<String,Integer> m1=new HashMap<String,Integer>();
		
		m1.put("English", 90);
		m1.put("Hindi", 92);
		m1.put("Maths", 87);
		m1.put("Science", 67);
		m1.put("Social Study", 75);
		System.out.println(m1);
		
		Set<String> s1=		m1.keySet(); //only fetch keys
		
		Collection<Integer> c1=	m1.values();//you can fetch only values
		
		System.out.println("Iterating keys:");
		for(   String s3            :   m1.keySet()              )
		{
			System.out.println(s3);
		}
		System.out.println("Iterating Values:");
		for(   Integer s5          :   m1.values()              )
		{
			System.out.println(s5);
		}
		System.out.println("Iterating Keys and Values:");
		for(  Entry<String,Integer> s6      :       m1.entrySet())
		{
			System.out.println(s6);
		}
		
		Set<Entry<String,Integer>> c2=		m1.entrySet();//fetch both
		System.out.println("Iterating Keys and Values using Iterator:");
		Iterator<Entry<String,Integer>> i1=	c2.iterator();
		
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
		
		
	}
	
	
	
}
