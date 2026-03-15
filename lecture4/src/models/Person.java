package models;

public class Person {
	private int id;
	private String name;
	private static int count;
	private final String prof = "Programmer";

	public void setId(int id) {
		this.id = id;

	}

	public void setName(String name) {
		this.name = name;

	}
	
	public int getId() {
		return id;
		
	}
	public String getName() {
		return name;
	
}
}
