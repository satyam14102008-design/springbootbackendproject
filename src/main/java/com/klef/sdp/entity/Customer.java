package com.klef.sdp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer_table")
public class Customer 
{
	
   @Id // primary key = unique + not null
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name="customer_id")
   private int id;
   @Column(name="customer_name",length=100,nullable = false)
   private String name;
   @Column(length=20,nullable = false)
   private String gender;
   @Column(nullable = false)
   private double salary;
   @Column(name="customer_email",length = 50,unique = true,nullable = false)
   private String email;
   @Column(length = 50,nullable = false)
   private String password;
   public String getPassword() {
	return password;
}
   public void setPassword(String password) {
	this.password = password;
   }
   @Column(length = 20,nullable = false,unique = true)
   private String contact;
   @Column(nullable = false)
   private String location;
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
	return gender;
   }
   public void setGender(String gender) {
	this.gender = gender;
   }
   public double getSalary() {
	return salary;
   }
   public void setSalary(double salary) {
	this.salary = salary;
   }
   public String getEmail() {
	return email;
   }
   public void setEmail(String email) {
	this.email = email;
   }
   public String getContact() {
	return contact;
   }
   public void setContact(String contact) {
	this.contact = contact;
   }
   public String getLocation() {
	return location;
   }
   public void setLocation(String location) {
	this.location = location;
   }
}