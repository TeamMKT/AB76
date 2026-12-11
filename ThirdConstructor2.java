package javaBasics;
/*cONSTUTCOR Overloading:
 * Developing multiple cons but with varition in the argument list.
 * varition in the argument list mean :
 * a) number of arguments can be different
 * b) Order fo occurance of the arguments can be different
 * 
 */
 class ThirdConstructor2 
{
	 ThirdConstructor2()//this is my cons
	 {
		 this("Suresh");
		 System.out.println("This is my cons 1");
	 }
	 ThirdConstructor2(int a)//this is my cons
	 {
		 System.out.println("This is my cons 2");
	 }
	 ThirdConstructor2(String name)//this is my cons
	 {
		 this(90);
		 System.out.println("This is my cons 3");
	 }
	 ThirdConstructor2(double d)//this is my cons
	 {
		 this();
		 System.out.println("This is my cons 4");
	 }
	public static void main(String [] args)
	{
		new ThirdConstructor2(3.14);
    
 
	}
	
	
}
