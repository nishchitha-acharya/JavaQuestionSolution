
public class LargestStringFromArrayOfSrring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	String[] str = {"java", "python"};
	String longest ="";
	
	for(int i=0;i<str.length;i++)
	{
		
		if(str[i].length()>longest.length())
		{
			longest =str[i];
		}
	}
	System.out.println("Longest word is : " +longest+ " and count is : " +longest.length());
	
	}
}
