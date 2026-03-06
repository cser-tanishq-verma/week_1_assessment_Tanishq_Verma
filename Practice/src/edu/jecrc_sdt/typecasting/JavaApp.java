package edu.jecrc_sdt.typecasting;

public class JavaApp {
	public static void execution() {
//		Typecasting tc=new Typecasting();
//		tc.widening();
//		tc.narrowing();
//		tc.boxing();
//		tc.autoboxing();
//		tc.unboxing();
//		tc.autounboxing();
		
		Employee e=new SoftDev();
		e.entry();
		e.meeting();
		e.exit();
		
		SoftDev sd=(SoftDev)e;
		sd.task();
		sd.revserseKT();
		
		e=new SoftTest();
		e.entry();
		e.meeting();
		e.exit();
		
		SoftTest st=(SoftTest)e;
		st.task();
		st.revserseKT();
	}
	
}
