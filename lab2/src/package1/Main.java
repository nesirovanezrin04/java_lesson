package package1;

import package2.Book;
import package2.Library;

public class Main {
	public static void main(String[] args) {
		Book book1 = new Book();
		Book book2 = new Book(1, "Python Basics", "Guido van Rossum", 300);
		Book book3 = new Book(2, "C++ Mastery", "Bjarne Stroustrup", 600);

		book1.displayBook();
		book2.displayBook();
		book3.displayBook();

		Library lib1 = new Library();
		Library lib2 = new Library("City Library", "City");
		Library lib3 = new Library(100, "Community Library");

		lib1.displayLibrary();
		lib2.displayLibrary();
		lib3.displayLibrary();
	}
}
