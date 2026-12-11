package module2;
abstract class AbcParent           //abstract class
{
	abstract void add();//this is what i am going to expose to 3rd party
	//abstract method
}
public class Abc extends AbcParent          //concrete Class
{
	public static void main(String[] args) //concrete Method
	{
		
	}
	void add() //concrete Method
	{
		System.out.println("Real Logic will be here");//which we are not exposing to 3rd party company
	}
}
