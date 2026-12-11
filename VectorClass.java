package module2;

import java.util.Enumeration;
import java.util.Vector;

public class VectorClass 
{
	public static void main(String[] args) 
	{
		
		Vector<String> v1=new Vector<String>();
		v1.addElement("Abhinav");
		v1.addElement("Shashank");
		v1.addElement("Pallavi");
		v1.addElement("Muskan");
		v1.addElement("Chauhan");
		
		System.out.println(v1);

		v1.iterator();
		
		v1.listIterator();
		
		Enumeration<String> e1=	v1.elements();
		
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
		
	}
}
