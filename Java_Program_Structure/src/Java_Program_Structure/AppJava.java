/**
 * 
 */
package Java_Program_Structure;

/**
 * 
 */
public class AppJava {
	public static void execution() {
		Student.city="jaipur";
		Student.state="rajasthan";
		
		Student student1= new Student(1,"tanishq","tanishq@gmail.com",1234);
//		student1.id=1;
//		student1.name="tanishq";
//		student1.emailid="tanishq@hgmail.com";
		student1.display();
		
		Student student2=new Student(2,"bad","bad@123",1234);
//		student2.id=2;
//		student2.name="badboi";
//		student2.emailid="badboi@badmash.com";
		student2.display();
		
	}
}
