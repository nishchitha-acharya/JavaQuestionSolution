
public class Revision {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {1, 2, 3,  4, 5, 7, 8};
		
		int n = a.length+1;
		int total = n*(n+1)/2;
		int sum =0 ;
		for(int i=0;i<a.length;i++)
		{
			sum = sum +a[i];
		}
		int missingNumber = total - sum;
		System.out.println(missingNumber);

	}

}
