package edu.jecrc_sdt.abstraction;

public class JavaScript extends ProgrammingLanguage implements FrontEndTech, BackEndTech{

	@Override
	public void backendLayer() {
		// TODO Auto-generated method stub
		System.out.println("compatible with DB");
	}

	@Override
	public void frontendLayer() {
		// TODO Auto-generated method stub
		System.out.println("compatible with HTML and CSS");
	}

	@Override
	public void feature() {
		// TODO Auto-generated method stub
		System.out.println("Object Oriented");
	}
	
}
