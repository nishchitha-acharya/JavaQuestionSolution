package NewPackage;

public class ReverseString {

	public static String reverseString(String name1)
	{
		
		String reverseValue ="";
		String[] words = name1.split(" ");
		for(String word : words)
		{
			
			String reverse ="";
			for(int i=word.length()-1 ; i>=0 ;i--)
			{
				reverse = reverse + word.charAt(i);
			}
			
			reverseValue = reverseValue + "%" + " "+ reverse;
		}
		return reverseValue;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "this is nishchitha";
		System.out.println(reverseString(name));
		

	}

}
