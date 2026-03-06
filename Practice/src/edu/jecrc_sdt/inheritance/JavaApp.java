/**
 * 
 */
package edu.jecrc_sdt.inheritance;

/**
 * 
 */
public class JavaApp {
	public static void execution() {
//		System.out.println(Child1.sv);
//		Child1.sm();
//		
//		Child1 ch1=new Child1();
//		System.out.println(ch1.nsv);
//		ch1.nsm();

		//		SoftwareDev dev1=new SoftwareDev();
//		dev1.id=1;
//		dev1.name="Tanishq";
//		dev1.displaySoftwareDevelopmentDetails();
		
//		Student s1=new Student(1,"tanishq","tanishq@gamil.com",733977619);
//		s1.displayStudentDetails();
		
		Parent p=new Parent();
		System.out.println(p instanceof Parent);
		System.out.println(p instanceof Child1);
		
		Child1 c=new Child1();
		System.out.println(c instanceof Child1);
		System.out.println(c instanceof Parent);
	}
}
