package lesson;

public class Main {
	public static void main(String[] args) {
		Person.prof = 999;

		Person p1 = new Person();
		p1.id = 9;
		p1.name = "Hesen";

		System.out.println(p1.name + " " + p1.id + " " + p1.prof);

		Person person = new Person(5, "Aysel");

		Person.prof = 111;

		System.out.println(person.id + " " + person.name);

		System.out.println(p1.name + " " + p1.id + " " + person.prof);
		System.out.println(p1.prof);

	}
}