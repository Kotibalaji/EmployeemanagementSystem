package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String password;
    private double salary;
    private String gender;
    private int age;
    
    private String department;
    private String email;

    // No-args constructor (required by JPA)
    public Employee() {}

    // All-args constructor (optional)
   
    // Getters & Setters
    public Long getId() { return id; }
    public Employee(String name, String password, double salary, String gender, int age, String department,
			String email) {
		super();
		this.name = name;
		this.password = password;
		this.salary = salary;
		this.gender = gender;
		this.age = age;
		this.department = department;
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Employee(Long id, String name, String password, double salary, String gender, int age, String department,
			String email) {
		super();
		this.id = id;
		this.name = name;
		this.password = password;
		this.salary = salary;
		this.gender = gender;
		this.age = age;
		this.department = department;
		this.email = email;
	}

	public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", salary=" + salary +
                ", department='" + department + '\'' +
                '}';
    }
}