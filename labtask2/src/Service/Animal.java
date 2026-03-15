package Service;

public class Animal {
	private String name;
	private int age;
	private boolean run;
	private boolean fly;
	
	
	public Animal(String name,int age,boolean run,boolean fly) {
		this.name=name;
		this.age=age;
		this.run=run;
		this.fly=fly;
	}
	
	public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
    	return age;
    }
    
    public void setAge(int age) {
    	this.age=age;
    }
    
    public boolean getRun() {
    	return run;
    }
    
    public void setRun(boolean run) {
    	this.run=run;
    }
    
    public boolean getFly() {
    	return fly;
    }
    
    public void setFly(boolean fly) {
    	this.fly=fly;
    }
    
    public void info() {
    	System.out.println("Name:"+name);
    	System.out.println("Age;"+age);
    	System.out.println("Run function:"+(run? "Yes":"No"));
    	System.out.println("Fly function:"+(fly? "Yes":"No"));
    	System.out.println();
    
    }
}
