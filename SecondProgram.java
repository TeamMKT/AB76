package javaBasics;

 class SecondProgram 
{
	 SecondProgram()//this is my cons
	 {
		 System.out.println("This is my cons");
	 }
	 static void add()
	 {
		System.out.println("Addition Program"); 
		//sub();
	 }
	 static void sub()
	 {
			System.out.println("Subtraction Program"); 
	 }
	public static void main(String [] args)
	{
		SecondProgram s1=new SecondProgram();
		System.out.println("Main Method");
		add();
		sub();
		SecondProgram s2=new SecondProgram();
	}
	
	
}
