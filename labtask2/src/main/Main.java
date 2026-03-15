package main;

import Service.Animal;
import Service.Student;

public class Main {
	public static void main(String[] args) {

		Animal animal1 = new Animal("dog", 10, true, false);
		Animal animal2 = new Animal("cat", 11, false, false);
		Animal animal3 = new Animal("bird", 5, false, true);

		animal1.info();
		animal2.info();
		animal3.info();

		Student student1 = new Student(1, "Ali", "Memmedov", 3, 3.5, 2);
		Student student2 = new Student(2, "Nermin", 7);
		Student student3 = new Student(3, "Anar", 6.0);

		student1.info();
		student2.info();
		student3.info();

		System.out.println("Total number of students: " + Student.getStudentCount());

	}
}