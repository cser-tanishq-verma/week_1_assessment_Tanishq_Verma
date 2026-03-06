/**
 * 
 */
package edu.jecrc_sdt.practice;

/**
 * 
 */
public class JavaApp {
	public static void execution() {
		Student s1=new Student(1,"tanishq","tanishq@email",733977619);
		Project p1=new Project(1,"cric11","cricket");
		s1.displayStudentDetails();
		s1.createProject(p1);
		s1.readProject();
		s1.updateProject(1, "foot11","footbll");
		s1.readProject();
	}
}
