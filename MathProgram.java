package module2;

public class MathProgram 
{
	public static void main(String[] args) 
	{
	int add=	Math.addExact(10087654, 2087650);
		System.out.println(add);
		Math.subtractExact(add, add);
		
	//	Math.multiplyExact(add, add);
		
		
		int c=	Math.min(1, 9999);
		System.out.println(c);
		
		
	System.out.println(Math.max(1234, 345654345));
	System.out.println(Math.abs(-87654));
	
	double value=	Math.random();
	System.out.println(value);
	int r=7;
	double areaOfCircle=Math.PI*r*r;
	System.out.println(areaOfCircle);
	double v1=	Math.sqrt(55);
	System.out.println(v1);
	
	
	}
}
