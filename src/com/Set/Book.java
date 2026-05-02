package com.Set;

public class Book {
	private String name;
	private String price;
	private String copy;
	private String Author;
	
	public Book(String name, String price, String copy, String author) {
		super();
		this.name = name;
		this.price = price;
		this.copy = copy;
		Author = author;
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

	public String getCopy() {
		return copy;
	}

	public void setCopy(String copy) {
		this.copy = copy;
	}

	public String getAuthor() {
		return Author;
	}

	public void setAuthor(String author) {
		Author = author;
	}
	
	

}
