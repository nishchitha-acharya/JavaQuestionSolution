
public class MaxMinInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 8, 1, 2, 3, 5, 4};
		// int min =a[0];

		MaxMinInArray array = new MaxMinInArray();
		array.minArray(a);
		array.maxArray(a);
	}
    public void minArray(int a[]) {
		int min = a[0];
		for (int i = 0; i < a.length; i++) {
			{
				if (min > a[i]){
					min = a[i];
				}
			}
		}
		System.out.println("Minimum value is :"+min);
	}

	public void maxArray(int a[]) {
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			{
		         if (max < a[i]) {
					max = a[i];
				}
			}
		}
		System.out.println("Maximum value is :"+max);

	}

}
