package module2;
public class TypeCasting extends Object
{
	public static void main(String[] args) 
	{
		//int into double
		int q=100;
		double w1=	q;//widening implicit
		System.out.println(w1);
		double w2=(double)	q;//widening explicitely
		System.out.println(w2);
		
		
		//double into int
		
		double a=10.89;
		int b	=(int)a;
		System.out.println(b);//narrowing explicitely
		
		
		Object o1=	new TypeCasting();
	//upcasting-impclicitely
		
		
		Object o2=(Object)new TypeCasting();
		//upcasting-explicitely
		
		
		
		
		


		
	}
}
