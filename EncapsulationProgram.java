package module2;
class SensitiveInformation
{

	private  int age=30;//updated this value
	
	public int getAge()
	{
		return age;
	}
	
	public void setAge(int age)
	{
		this.age=age;
	}
	String emailid="randomperson@gmail.com";

	public String getEmailid()
	{
		return emailid;
	}
	public void setEmailid(String emailid)
	{
		this.emailid=emailid;
	}
	
	public boolean getAnswer() {
		return answer;
	}

	public void setAnswer(boolean answer) {
		this.answer = answer;
	}
	boolean answer=false;
	
	
	
}
public class EncapsulationProgram 
{
	public static void main(String[] args) 
	{
		SensitiveInformation s1=new SensitiveInformation();
		s1.setAge(20);
		
		System.out.println(s1.getAge());
		
		s1.setEmailid("manohar@gmail.com");
		System.out.println(s1.getEmailid());
		
		s1.setAnswer(true);
		System.out.println(s1.getAnswer());


	}
}
