package module2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;

public class ThrowProgram 
{
	public static void main(String[] args) throws NullPointerException,IndexOutOfBoundsException, InterruptedException, FileNotFoundException, MalformedURLException
	{
		
	if(1>1)
	{
		throw new NullPointerException("");
	}
	else if(1==23)
	{
		throw new IndexOutOfBoundsException();
	}
	
		for(int i=0;i<10;i++)
		{
			Thread.sleep(2000);
			System.out.println(i);
		}
	
		FileInputStream f1=new FileInputStream("C:\\Users\\MKT\\eclipse-workspace\\Ab70Maven\\test-output\\ExcelSheet\\Manish.xlsx");
		
		
		URL u1=new URL("https://www.amazon.in");
		
		
		
	}
}
