package NewPackage;

import java.util.HashSet;

public class FindMissingValue {

	
	public static int findMissingValue(int[] a1)
	{
		HashSet<Integer> value = new HashSet<Integer>();
		
		for(int a: a1)
		{
			if(a>0) {
			value.add(a);
			}
		}
		int smallest = 1;
		
		while(value.contains(smallest))
		{
			smallest++;
		}
		
		return smallest ;
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]  = {1,4,3,4,6};
		System.out.println(findMissingValue(a));

	}

}
