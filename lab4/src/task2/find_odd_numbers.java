package task2;

import java.util.Scanner;

public class find_odd_numbers {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("number:");
		while (true) {
			int num = scanner.nextInt();
			if (num % 2 == 0) {
				System.out.println("it is even");
				break;
			}

		}
		scanner.close();

	}
}