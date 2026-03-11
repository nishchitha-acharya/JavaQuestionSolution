import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class SortingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] str = { "banana", "apple", "mango", "Apple" };

		ArrayList<String> ary = new ArrayList<>();
		ary.add("Apple");
		ary.add("mango");
		ary.add("banana");
		ary.add("apple");
		Collections.sort(ary);
		System.out.println(ary);

		Arrays.sort(str);
		System.out.println(Arrays.toString(str));

		// Listing

		List<String> names = new ArrayList<>();
		names.add("nish");
		names.add("acharya");
		names.add("nish");
		System.out.println(names);

		// set
		Set<String> uniqueNames = new HashSet<>(names);
		System.out.println(uniqueNames);

		// Sorting
		Collections.sort(names);
		System.out.println(names);

		// reverse
		Collections.reverse(names);
		System.out.println(names);

		// Shuffle
		Collections.shuffle(names);
		System.out.println(names);
		
	        
		 long startLinkedList = System.nanoTime();    
		// Inserting and deleting
		List<String> a = new ArrayList<>();
		a.add("A");
		a.add("B");
		a.add("D");
		 //long startLinkedList = System.nanoTime();
		a.add(2, "C");
		System.out.println(a);
		a.remove(0);
		System.out.println(a);
		 long endLinkedList = System.nanoTime();
		 System.out.println(startLinkedList);
		 System.out.println(endLinkedList);
		 
		List<String> test1 = new ArrayList<String>();
		test1.add("java");
		test1.add("java");
		test1.add("ruby");
		test1.add("python");
		test1.add("python");
		
		Set<String> newset = new HashSet<String>(test1);
		System.out.println("Duplicate values are" +newset);
		
		//duplicates
		String[] nish = {"java","java", "python", "ruby", "java"};
		for(int i=0;i<nish.length;i++)
		{
			{
				for(int j=i+1;j<nish.length;j++)
				{
					if(nish[i].equalsIgnoreCase(nish[j]))
					{
						System.out.println("duplicate value is " +nish[i]);
						break;
					}
					
				}
			}
			
			
		}
		
		
	}

}
