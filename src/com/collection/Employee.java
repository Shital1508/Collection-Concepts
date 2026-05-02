package com.collection;

public class Employee {
	private int id;
	private String name;
	private String Gender;
	private String dep;
	private String salary;
	
	public Employee(int id, String name, String gender, String dep, String salary) {
		super();
		this.id = id;
		this.name = name;
		Gender = gender;
		this.dep = dep;
		this.salary = salary;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return Gender;
	}

	public void setGender(String gender) {
		Gender = gender;
	}

	public String getDep() {
		return dep;
	}

	public void setDep(String dep) {
		this.dep = dep;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}
	
	

}
