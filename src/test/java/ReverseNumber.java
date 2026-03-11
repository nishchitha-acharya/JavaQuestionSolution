
public class ReverseNumber {

	public static void main(String[] args) {
	
		
		int number =123;
		int reversed_num = 0;
		while(number!=0)
		{
			int digit =number % 10;
			reversed_num = reversed_num*10 + digit ;
			number/=10;
		}

		System.out.println(reversed_num);
	}
	
}

