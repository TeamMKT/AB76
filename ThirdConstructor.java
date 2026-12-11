package javaBasics;
/*cONSTUTCOR Overloading:
 * Developing multiple cons but with varition in the argument list.
 * varition in the argument list mean :
 * a) number of arguments can be different
 * b) Order fo occurance of the arguments can be different
 * 
 */
 class ThirdConstructor 
{
	 ThirdConstructor()//this is my cons
	 {
		 this(90);//this calling statement
		 System.out.println("This is my cons 1");
	 }
	 ThirdConstructor(int a)//this is my cons
	 {
		 this("Suresh");
		 System.out.println("This is my cons 2");
	 }
	 ThirdConstructor(String name)//this is my cons
	 {
		 System.out.println("This is my cons 3");
	 }
	public static void main(String [] args)
	{
		new ThirdConstructor();
    
 
	}
	
	
}
