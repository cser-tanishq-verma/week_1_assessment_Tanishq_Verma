package edu.jecrc_sdt.set;

public class Prodcut {
	int id;
	String name;
	String product;
	double price;
	public Prodcut(int id, String name, String product, double price) {
		this.id = id;
		this.name = name;
		this.product = product;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", product=" + product + ", price=" + price + "]";
	}
	
}