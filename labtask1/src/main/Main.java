package main;

import java.util.Scanner;

import Service.Utilities;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Enter first number: "); // 11th task
		int number1 = scanner.nextInt();
		System.out.print("Enter second number: ");
		int number2 = scanner.nextInt();
		System.out.print("Enter third number: ");
		int number3 = scanner.nextInt();
		System.out.print("Enter fourth number: ");
		int number4 = scanner.nextInt();

		Utilities.compare(number1, number2, number3, number4);

		scanner.close();

		System.out.println(Utilities.isPrime(7)); // 18th task

	}
}