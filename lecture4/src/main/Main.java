package main;

import models.Person;

//encapsulation
public class Main {
	public static void main(String[] args) {
		Person p = new Person();

		p.setName("Nubar");

		System.out.println(p.getName());
	}

}
