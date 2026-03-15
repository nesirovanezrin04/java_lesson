package lesson;

import java.util.Scanner;

public class lesson {
	int global=9;//instant
	static int staticGlobal=19;//static
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		lesson j=new lesson();
		int a,b,c;
		System.out.println(j.global);
		System.out.println(staticGlobal);
	System.out.println("enter numbers");
	a=sc.nextInt();
	b=sc.nextInt();
	c=sc.nextInt();
	}
}
