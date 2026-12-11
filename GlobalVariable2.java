package javaBasics;
public class GlobalVariable2 
{
	static int a=100;//global variable --it has to be accessed in static way
	 int b=200;//instance variable-this has to be acccsed in non static way
	
	public static void main(String[] args) 
	{
		System.out.println(a);
		GlobalVariable2 g1=new GlobalVariable2();
		System.out.println(g1.b);
		
		/* HOw to Update the value of Local and global variable*/
		
		a=70;
		System.out.println(a);//this is the way you need to update the value of global variable which is static in nature
		g1.b=100;//this is the way you need to update the value of global variable which is instance in nature
		System.out.println(g1.b);//this is the way you need to update the value of global variable which is static in nature

	}
}
