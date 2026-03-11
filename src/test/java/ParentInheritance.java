
public class ParentInheritance {

	
		// TODO Auto-generated method stub
		
		
		String newString = "madam";
		//String rev = "";

	
	public void palindromeCheck(String str) {
		String rev="";
		for(int i=str.length()-1;i>=0;i--)
		{
			rev = rev +str.charAt(i);
		}
		System.out.println(rev);
		}
	
	public void printVariable()
	{
		System.out.println(newString);
	}

}
