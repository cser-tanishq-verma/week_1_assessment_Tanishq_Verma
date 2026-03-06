/**
 * 
 */
package edu.jecrc_sdt.inheritance;

/**
 * 
 */
public sealed class Employee permits SoftwareDev,SoftwareTest { 
	int id;
	String name;
	String mailid;
	long number;
	static String city;
	static String state;
	static String country;
	public void entry() {
		System.out.println("Epm entered into campus");
	}
	public void login() {
		System.out.println("Epm logged in into office");
	}
	public void meeting() {
		System.out.println("Epm attending meeting");
	}
	public void logout() {
		System.out.println("Epm logged out from office");
	}
	public void exit() {
		System.out.println("Epm exited from campus");
	}
}
