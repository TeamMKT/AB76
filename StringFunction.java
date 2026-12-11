package module2;

public class StringFunction 
{
	
	public static void main(String[] args) 
	{
		String a="School";
		//length=6
        //012345	it follow indexing
boolean b1=	a.equals("School");
System.out.println(b1);
String d1=	a.substring(2);
System.out.println(d1);
String c1=	a.substring(0, 4);//String between 0 to 3
System.out.println(c1);

System.out.println(a.charAt(0));

String b=	a.concat(" is Good");
System.out.println(b);


System.out.println(a.toUpperCase());


System.out.println(a.toLowerCase());

int c=	a.indexOf('c');
System.out.println(c);
	
	}
}
