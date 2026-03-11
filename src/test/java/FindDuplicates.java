import java.util.HashSet;
import java.util.Set;

public class FindDuplicates {
	
	public static void main(String[] args) {
		
		
		int[] a = {1,2,3,1,2,1};
		
		HashSet<Integer> seen = new HashSet<>();
		
		
		HashSet<Integer> duplicates = new HashSet<>();
		 for (int num : a) {
	            if (seen.contains(num)) {
	                duplicates.add(num); // already seen before, so it's a duplicate
	            } else {
	                seen.add(num); // first time seeing this number
	            }
	        }
		 System.out.println(duplicates);
		 
	}
	
	
	
}



