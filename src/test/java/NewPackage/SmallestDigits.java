package NewPackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SmallestDigits {
	
	
	public static String smallestValue(int digit)
	{
		List<Integer> value = new ArrayList<Integer>();
		if(digit==0)
		{
			return "0";
		}
		while(digit>9)
			{
				value.add(9);
				digit = digit - 9;
			}
		
		
		value.add(digit);
		Collections.reverse(value);
		
		StringBuilder sb = new StringBuilder();
		for(int d : value )
		{
			sb.append(d);
			
		}
		return sb.toString();
		
	
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(smallestValue(19));

	}

}
