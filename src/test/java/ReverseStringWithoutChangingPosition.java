
public class ReverseStringWithoutChangingPosition {
	public static void main(String[] args) {
		
		
		String str ="hello my name is nishchitha";
		
		ReverseStringWithoutChangingPosition rev = new ReverseStringWithoutChangingPosition();
		System.out.println(rev.reversedString(str));
		
		
		
	}
	public String reversedString(String input)
	{
		String[] words =input.split(" "); //split with space
		String result ="";
		
		for(String word : words)
		{
			char[] ch= word.toCharArray();
			String reverse ="";
			
			for(int i=ch.length-1; i>=0 ;i--)
			{
				reverse+=ch[i]; //append 
			}
			
			result += reverse+ " ";
		}
		
		return result.trim();
		
	}
	
}