package javaBasics;
public class GlobalVariable3 
{
	static int a=100;//global variable --it has to be accessed in static way
	 int b=200;//instance variable-this has to be acccsed in non static way
	static int z;//default value
	static String j;//default value
	public static void main(String[] args) 
	{
		System.out.println(z);
		System.out.println(j);

	}
}
