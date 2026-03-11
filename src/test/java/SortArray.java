import java.util.Arrays;

public class SortArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		int a[] ={1,2,5,6,0};
		
	    for(int i=0;i<a.length;i++)
	    {
	        for(int j=0;j<a.length-1-i;j++)
	        {
	            if(a[j]>a[j+1])
	            {
	                int temp = a[j];
	                a[j]=a[j+1];
	                a[j+1]=temp;
	            }
	        }
	    }
	    System.out.println(Arrays.toString(a));
	    Arrays.equals(a, a);
	    for(int num : a)
	    {
	        System.out.print(num+ " " );
	    }
		
	}
	
	}

