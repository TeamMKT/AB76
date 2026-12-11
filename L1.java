package module2;
//Method Overriding:
//Developing a method in the sub class with the same name and signature 
//but with different implementation is called as Method Overriding.
/*
 * Rules to achieve Method Overriding:						
						
1. The 2 class must have relationsip						
2. Both class should have the method with same name and same signature but with different implemenattion						
3. You can only override non static methods so make sure the above method is only NOn static						
 */

class L2
{
	final void login()
	{
		System.out.println("Login using mobile No");

	}
}
public class L1 extends L2
{
	void lohadgvydbinfod()
	{
		System.out.println("Login using EMailid");
		//super.login();//keyword super
	}
	
	public static void main(String[] args) 
	{
		if(false)
		{
		L1 l1=new L1();
		l1.login();
		}
		else
		{
			L2 l2=new L2();
			l2.login();
		}
		}
}
