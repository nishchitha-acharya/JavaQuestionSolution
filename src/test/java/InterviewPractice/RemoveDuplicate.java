package InterviewPractice;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,2,3,1,2 , 4, 5,5};
		Set<Integer> seen = new HashSet<>();
		Set<Integer> duplicates = new HashSet<>();
		
		for(int num: arr)
		{
			if(seen.contains(num))
			{
				duplicates.add(num);
			}
			else
			{
				seen.add(num);
			}
		}
		
		System.out.println(duplicates);

	}

}
