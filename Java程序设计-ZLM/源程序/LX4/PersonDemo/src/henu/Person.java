package henu;

public class Person {
	public String name;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void printName() {
		System.out.println("My name is " + this.getName());
	}
}
