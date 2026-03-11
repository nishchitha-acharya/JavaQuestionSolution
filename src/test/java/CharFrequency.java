
public class CharFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 String str = "automation";
	        String checked = "";

	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            if (checked.indexOf(ch) == -1) { // Check if character is already counted
	                int count = 0;

	                for (int j = 0; j < str.length(); j++) {
	                    if (str.charAt(j) == ch) {
	                        count++;
	                    }
	                }

	                System.out.println(ch + " : " + count);
	               // checked += ch; // Mark this character as counted
	            }
	      //  System.out.println(ch + " : " + count);
	        }
	    }
}

//}
