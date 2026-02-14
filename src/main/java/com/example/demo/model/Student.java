package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class Student {
//encapsulation using oops to mapp 
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	@Column(name="student_id")
	private long id;//object relational mapping
	
	@Column(name="student_name")
	private String name;
	
	public Student(String name) {
		this.name=name;
	}
	public Student() {
		this.name=name;
	}
	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
}
