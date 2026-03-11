import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class SecondLargest {
    public static void main(String[] args) {
    
    	int a [] = {1,2,37, 35,2};
    	int largest = a[0];
    	int seondLargest = a[0];
    	for(int i =0;i<a.length;i++)
    	{
    		if(a[i]>largest)
    		{
    			seondLargest = largest;
    			largest = a[i];
    		}else if(a[i]>seondLargest && a[i]!=largest)
    		{
    			seondLargest = a[i];
    		}
    		
    	}
    	System.out.println(seondLargest);
    	
    	
    }
}