package task1;

import java.util.Scanner;

public class sum_numbers {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int sum=0;
		
		System.out.println("Enter numbers:");
		
		for (int i=0;i<10;i++) {
			int num=scanner.nextInt();
			if (num>20) {
				sum +=num;
			}
		}
		System.out.println("The sum of numbers:" +sum);
		scanner.close();
	}
}
