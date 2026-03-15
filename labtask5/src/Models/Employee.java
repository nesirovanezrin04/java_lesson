package Models;

abstract class Employee {
    protected String name;
    protected double salary;
    public static int totalEmployees = 0;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    public abstract void calculateBonus(int percentage);

    public void printDetails() {
        System.out.println("Employee Name: " + name + ", Salary: $" + salary);
    }
}
