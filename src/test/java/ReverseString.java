
public class ReverseString {
	
	public static void main(String[] args) {
		// Using Loops
		String name = "Nishchitha";
		String new_name = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			new_name = new_name + name.charAt(i);
		}
		System.out.println(new_name);

		// Using String Buffer
		String email = "Nishchitha@yahoo.com";
		StringBuffer buffer = new StringBuffer(email);
		StringBuffer reversedEmail = buffer.reverse();
		String new_email = reversedEmail.toString();
		System.out.println(new_email);

	}

}
