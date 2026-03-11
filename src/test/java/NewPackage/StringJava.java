package NewPackage;

public class StringJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "nishchitha acharya";
		
		System.out.println("length of a string " + str.length()); //total legth
		System.out.println("5th character i s: " + str.charAt(5)); //5th character
		System.out.println("replace of a string :  " + str.replace("nishchitha", "akshitha"));
		System.out.println("substring of a string : " + str.substring(0, 4)); //total legth//total legth
		
		String[] words = str.split(" ");
		for(String word : words)
		{
			System.out.println(word);
		}
		


	}

}
