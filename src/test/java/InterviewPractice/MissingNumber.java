package InterviewPractice;

public class MissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {1, 2, 3, 5};
		int num =5;
		int expectedSum  = num*(num+1)/2;
		int actualSum= 0;
		
		for(int n : a)
		{
			actualSum=	n+actualSum;
		}
		
		System.out.println("missing numbeer is :" +( expectedSum-actualSum));
		

	}

}
