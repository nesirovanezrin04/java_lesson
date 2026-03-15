package package2;

public class Book {
	int id;
	String name;
	String author;
	int pageCount;
	static String publish;

	public Book() {
		
	}
	
	public Book(int id, String name, String author, int pageCount) {
		this.id = id;
		this.name = name;
		this.author = author;
		this.pageCount = pageCount;
	}

	public void displayBook() {
		System.out.println("Book ID: " + id + ", Name: " + name + ", Author: " + author + ", Pages: " + pageCount
				+ ", Publisher: " + publish);
	}
}
