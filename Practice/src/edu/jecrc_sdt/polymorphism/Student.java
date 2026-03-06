/**
 * 
 */
package edu.jecrc_sdt.polymorphism;

/**
 * 
 */
public class Student {
	String name;
	String email;
	long number;
	public Student(String name) {
		this.name = name;
	}
	public Student(String name, String email) {
		this(name);
		this.email = email;
	}
	public Student(String name, String email, long number) {
		this(name,email);
		this.number = number;
	}
	
	public void displayDetails() {
		System.out.println("student details");
		System.out.println("=================");
		System.out.println("name- "+name);
		System.out.println("email-"+email);
		System.out.println("number- "+number);
	}
}
