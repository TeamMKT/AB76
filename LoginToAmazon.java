package javaBasics;
public class LoginToAmazon 
{
	static void login(String emailid)
	{
	System.out.println(emailid);	
	}
	static void login(long mobileNo)
	{
		System.out.println(mobileNo);	
	}
	public static void main(String[] args) 
	{
		login("stbymkt@gmail.com");
		login(8009900785l);
	}
}
