import java.util.Arrays;

public class ReverseArrayOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//sort array
		String a[] = {"java","python", "c"};
		Arrays.sort(a);
		
		System.out.println(" "+Arrays.toString(a));
		

	String str = "java";

	String str2 = "ava";
	
	ReverseArrayOfString revArray= new ReverseArrayOfString();
	revArray.isPalindromeTest(str);
	revArray.isPalindromeTest(str2);
	
}
	public void isPalindromeTest(String str)
	{
		StringBuffer buffer = new StringBuffer(str);
		StringBuffer String_buffer= buffer.reverse();
		String reversed_value= String_buffer.toString();
		
		if(reversed_value.equals(str))
		{
			System.out.println("Palindrome");
		}else
		{
			System.out.println("Not Palindrome");
		}

	}
}
