package InterviewPractice;

public class checkSorted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {1, 2, 3};
		boolean isSorted = true ;
		for(int i=0;i<a.length-1; i++)
		{
			if(a[i]>a[i+1])
			{
				isSorted = false;
				break;
				
			}
		}
		
		System.out.println("sorted " +isSorted);

	}

}
