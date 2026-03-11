
public class PrimeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int number = 17;
		int count = 0;
		if (number <= 1) {
			System.out.println("not a prime number ");

		} else {
			for (int i = 2; i < number/2 ; i++) {

				if (number % i == 0)
					count++;
			}
			if (count > 2) {
				System.out.println("not prime number");
			} else {
				System.out.println("prime number");
			}

		}
	}

}
