package Models;

public class Person {
	public static String prof; // class var
	public int id;
	public int salary; // instant

	public static void changeProf(String prof) {
		prof = prof;
	}

	public void incSalary(int persentage) {
		System.out.println(this.salary + persentage);
	}

	public int increaseSalary(int salary) {
		return this.salary + salary;

	}

	public int increaseSalaryy(int persentage) { //2
		return this.salary + persentage;
	}
}