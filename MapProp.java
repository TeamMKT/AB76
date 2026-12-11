package module2;

import java.util.HashMap;
import java.util.Map;

public class MapProp 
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
		
		
		
		boolean b1=	m1.containsKey("Maths");
		boolean b2=	m1.containsValue(100);
		//	m1.clear();
		//boolean b1=	m1.isEmpty();
		System.out.println(b1);
		System.out.println(b2);
		Map<String,Integer> m3=new HashMap<String,Integer>();
		m3.put("Biology", 90);
		m3.put("CS", 92);
		m3.put("Network", 87);
		System.out.println(m3);
		
		m3.putAll(m1);
		System.out.println(m3);
	
		Map<Integer,String> m2=new HashMap<Integer,String>();
		m2.put(123432, "Ram");//bank account numbeer and costomer name
		m2.put(876544, "Mohini");//bank account numbeer and costomer name
		m2.put(987656, "Vaibhav");//bank account numbeer and costomer name
		m2.put(765678, "Smita");//bank account numbeer and costomer name
		m2.put(567654, "Aruna");//bank account numbeer and costomer name
		System.out.println(m2);
		
		
		
		boolean b4=	m2.equals(m1);
		System.out.println(b4);
	
		System.out.println(m2.get(765678));
		
		m2.putIfAbsent(54543454, "Manish");
	
		System.out.println(m2);
		
		m2.remove(987656);
		System.out.println(m2);
		
		m2.remove(123432,"Ram");
		System.out.println(m2);
		
		
		
	}
	
	
	
}
