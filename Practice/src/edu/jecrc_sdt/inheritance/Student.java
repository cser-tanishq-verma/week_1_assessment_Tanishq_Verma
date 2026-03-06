/**
 * 
 */
package edu.jecrc_sdt.inheritance;

/**
 * 
 */
public class Student {
	final int id;
	final String name;
	final String mailid;
	final long number;
	final static String city;
	final static String state;
	final static String country;
	
	static {
		city="jaipur";
		state="rajasthan";
		country="india";
	}
	
	public Student(int id, String name, String mailid, long number) {
		super();
		this.id = id;
		this.name = name;
		this.mailid = mailid;
		this.number = number;
	}
	
	public void displayStudentDetails() {
		System.out.println("Student Details");
		System.out.println("id- "+id);
		System.out.println("name- "+name);
		System.out.println("mailid- "+mailid);
		System.out.println("number- "+number);
		System.out.println("city- "+city);
		System.out.println("state- "+state);
		System.out.println("country- "+country);
		System.out.println();
	}
}
