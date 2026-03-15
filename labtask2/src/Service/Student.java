package Service;

public class Student {
    private int id;
    private String name;
    private String surname;
    private int groupNumber;
    private double GPA;
    private int course;

    private static int studentCount = 0;

    public Student(int id, String name, String surname, int groupNumber, double GPA, int course) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.groupNumber = groupNumber;
        this.setGPA(GPA);
        this.course = course;
        studentCount++;
    }

    public Student(int id, String name, int groupNumber) {
        this.id = id;
        this.name = name;
        this.groupNumber = groupNumber;
        studentCount++;
    }

    public Student(int id, String name, double GPA) {
        this.id = id;
        this.name = name;
        this.GPA = (validateGPA(GPA)) ? GPA : 0; 
        studentCount++;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getGroupNumber() {
        return groupNumber;
    }

    public void setGroupNumber(int groupNumber) {
        this.groupNumber = groupNumber;
    }

    public double getGPA() {
        return GPA;
    }

    public void setGPA(double GPA) {
    	System.out.println("invalid number");
        if (validateGPA(GPA)) {
            this.GPA = GPA;
        } else {
        	System.out.println("invalid number");
        }
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public void info() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Surname: " + surname);
        System.out.println("GroupNumber: " + groupNumber);
        System.out.println("GPA: " + GPA);
        System.out.println("Course: " + course);
        System.out.println("--------------------------------------------");
    }

    private boolean validateGPA(double GPA) {
        return GPA >= 0 && GPA <= 4;
    }

    public static int getStudentCount() {
        return studentCount;
    }
}