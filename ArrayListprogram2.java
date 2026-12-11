package module2;

import java.util.ArrayList;

public class ArrayListprogram2 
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
		
		boolean b1=	a2.isEmpty();
		System.out.println(b1);
		
		int i2=	a2.indexOf("Ram");
		System.out.println(i2);
		
		System.out.println(a2.size());
		
		
			a2.remove(1);
			System.out.println(a2);
			
			a2.remove("Manish");
			System.out.println(a2);

			
			
	}
}
