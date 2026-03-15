package main;

import Models.Person;
import Services.Services;

public class main {
public static void main(String[] args) {
	Person p1=new Person();
	p1.id=9;
	p1.salary=1200;
	p1.incSalary(50);
	int d=p1.increaseSalary(50);
	System.out.println(p1.increaseSalary(30));
	
	Services s=new Services();
	s.decrease(5, 3);
	s.divide(10, 5);
	Services.sum(2, 22);
}
}
