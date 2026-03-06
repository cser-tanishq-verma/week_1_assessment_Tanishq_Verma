package edu.jecrc_sdt.typecasting;

public sealed class Employee permits SoftDev ,SoftTest {
	public void entry() {
		System.out.println("employee entered");
	}
	public void meeting() {
		System.out.println("employee in meeting");
	}
	public void exit() {
		System.out.println("employee exited");
		System.out.println();
	}
}
