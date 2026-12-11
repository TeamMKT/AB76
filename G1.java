package module2;
 class G3
{
	 void abc()
	 {
		 System.out.println("Exposing the logic");
	 }
}
abstract class G2 extends G3
{
	abstract void bcd();

}
public class G1 extends G2
{
	void hgf()
	 {
		 System.out.println("Hinding the logic");
	 }
	public static void main(String[] args) 
	{
		
	}
	void bcd() {
		 System.out.println("Hinding the logic");

	}
}
