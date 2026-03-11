import java.util.HashSet;
import java.util.Set;

public class test1 {
	
	
	public static int test2(String a)
	{
		 Set<Character> set1 = new HashSet<>();
		int left =0 ;
				int max=0;
		
		for(int i=0;i<a.length();i++)
		{
			while(set1.contains(a.charAt(i)))
			{
				set1.remove(a.charAt(left));
				left++;
				
			}
			
			set1.add(a.charAt(i));
			max = Math.max(max, i - left + 1);
		}
		return max;
		
	}

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a1= "abcabcbb";
	System.out.println(	test2(a1));

	}
	
	

}
