import java.util.Arrays;

public class ReverseArrays {


	 public static void main(String[] args) {
	        int[] original = {10, 10};
	        int[] reversed = new int[original.length]; // new array of same size

	        int j = 0;
	        for (int i = original.length - 1; i >= 0; i--) {
	            reversed[j] = original[i];
	            j++;
	        }

	       System.out.println("Original array: " + Arrays.toString(original));
	       System.out.println("Reversed array: " + Arrays.toString(reversed));
	        boolean  isEqual =Arrays.equals(original ,reversed );
	        System.out.println(isEqual);
	        if(!isEqual)
	        {
	        	System.out.println("Not Palindrome");
	        }
	        else
	        {
	        	System.out.println("Palindrome");
	        }
	        
	    }
	 
	 
	}
	
   