package task2;

import java.util.Scanner;

public class main{
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        
        int result = Services.sum_digits(num);
        System.out.println("Sum of digits: " + result);
        
        scanner.close();
    }
}