package NewPackage;

public class Searching2DArray {

	public static boolean SearchArray(int[][] matrix , int target )
	{
		int rows = matrix.length;
		int cols = matrix[0].length;
		
		int row= 0;
		int col = cols-1;
		
		while(row<rows && col>=0)
		{
			if(matrix[row][col]==target) {
			
				return true;
			}
			
			else if(matrix[row][col]>target) {
			col--;
			
			}else {
			
				row++;
			
			}
		}
		return false;
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] matrix = {
				
				{1, 2, 3},
				{4, 5, 6},
				{7, 8, 9}
		};
		int target =13;
		
		boolean value = SearchArray(matrix, target);
		System.out.println(value);
		
	}

}
