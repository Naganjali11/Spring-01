package com.codegnan.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Component
public class Employee {
	@Value("10")
private int eno;
	@Value("Naganjali")
private String ename;
	@Value("27000")
private float esal;
	@Value("Hyderabad")
private String eaddr;

public void displayDetails(){
	System.out.println("Employee Number :"+eno);
	System.out.println("Employee Name :"+ename);
	System.out.println("Employee Salary :"+esal);
	System.out.println("Employee Address :"+eaddr);
	
	}
}
