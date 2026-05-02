package com.collection;

public class Book {
	private String name;
	private String price;
	private String qty;
	private String author;
	
	public Book(String name, String price, String qty,String author) {
		super();
		this.name = name;
		this.price = price;
		this.qty = qty;
		this.author=author;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getQty() {
		return qty;
	}

	public void setQty(String qty) {
		this.qty = qty;
	}
	
	public String getAuthor()
	{
		return author;
	}
	
	public void setAuthor()
	{
		this.author=author;
	}
	
	
	

}
