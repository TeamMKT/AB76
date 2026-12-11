package module2;
public class Studentprogram
{
	int rollno;//I V
	double pocketMoney;//
	String name;//
	void studentDetails(int a1,double b1,String c1)//Local variable
	{
		this.rollno=a1;
		this.pocketMoney=b1;
		this.name=c1;
		/*
		 * only when global and local variables are same only datatype not same
		 * global varibale sould be non static only[instance] and method should also be non static
		 * 
		 */
		
	}
	public static void main(String[] args) 
	{
		
		Studentprogram s1=new Studentprogram();
		s1.studentDetails(20,654.87, "Rohan");
		System.out.println(s1.rollno);
		System.out.println(s1.pocketMoney);//0.0
		System.out.println(s1.name);//null
	}
}
