package module2;

import java.util.ArrayList;

public class ArrayListprogram3 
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
		
		ArrayList<String> a3=new ArrayList<String>();
		a3.add("Mohini");
		a3.add("Ambiha");
		a3.add("Aruna");
		a3.add("Shiva");
		a3.add("Shashank");
		System.out.println(a3);
			a2.addAll(a3);
		System.out.println(a2);	
		
		boolean b1=	a3.equals(a2);
		System.out.println(b1);
		
		a2.removeAll(a3);
		
		System.out.println(a2);
		a3.clear();
		System.out.println(a3);
			
	}
}
