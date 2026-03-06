/**
 * 
 */
package edu.jecrc_sdt.inheritance;

/**
 * 
 */
public final class SoftwareDev extends Employee{
	String designation;
	double salary;
	String role;
	double incetive;
	static String department;
	static String branch;
	static String company;
	static {
		department="Software Development";
		branch="Jaipur";
		company="Capegemini";
		city="Jaipur";
		state="Rajasthan";
		country="India";
	}
	public void task() {
		System.out.println("Software Development");
	}
	public void reverseKT() {
		System.out.println("Explanation about latest Software Development tools and tech");
	}
	public void displaySoftwareDevelopmentDetails() {
		System.out.println("SD Details");
		System.out.println("---------------");
		System.out.println("ID- "+ id);
		System.out.println("name- "+name);
	}

}
