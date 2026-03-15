package package2;

public class Library {
	int id;
	String name;
	String address;
	int size;
	static int year;

	public Library() {
	
	}

	public Library(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public Library(int id, String name) {
		this.id = id;
		this.name = name;
		this.address = "Unknown";
	}

	public void displayLibrary() {
		System.out.println("Library ID: " + id + ", Name: " + name + ", Address: " + address + ", Size: " + size
				+ ", Established Year: " + year);
	}
}
