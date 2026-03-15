package Service;

public class Utilities {

	public static void compare(int number1, int number2, int number3, int number4) { // 11th task
		if ((number1 * number2) > (number3 * number4)) {
			System.out.println("yes");
		}
	}

	public static boolean isPrime(int number) { // 18th task
		if (number < 2) {
			return false;
		}
		for (int i = 2; i < number; i++) {
			if (number % i == 0) {
				return false;
			}
		}
		return true;

	}
}