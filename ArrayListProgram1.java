package module2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ArrayListProgram1 
{
	public static void main(String[] args) {
		ArrayList<Integer> a6=new ArrayList<Integer>();
		a6.add(123);
		a6.add(344);
		a6.add(311);
		a6.add(311);
		a6.add(311);
		a6.add(311);
		a6.add(311);
		a6.add(311);

		a6.add(909);
		a6.add(765);
		
		System.out.println(a6);
		
		HashSet<Integer> s1=new HashSet<Integer>(a6);
		
		System.out.println("Removing Duplicates->"+s1);
		
		
		List<Integer> a1=new ArrayList<Integer>();
		a1.add(123);
		a1.add(344);
		a1.add(311);
		a1.add(311);
		a1.add(311);
		a1.add(311);
		a1.add(311);
		a1.add(311);
		System.out.println(a1);
		
		Set<Integer> s2=new HashSet<Integer>(a1);
		
		System.out.println("Removing Duplicates->"+s2);
		
		
		Set<Integer> s3=new HashSet<Integer>(a1);
		s3.add(711);
		s3.add(111);
		s3.add(123);
		s3.add(422);
		s3.add(909);
		s3.add(909);
		s3.add(909);
		System.out.println(s3);

		
		List<Integer> a2=new ArrayList<Integer>(s3);
		a2.add(422);
		System.out.println(a2);

		
		
		
	}
}
