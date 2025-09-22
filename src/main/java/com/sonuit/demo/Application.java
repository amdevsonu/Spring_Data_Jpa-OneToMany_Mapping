package com.sonuit.demo;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		EmployeeRepository emprepo = context.getBean(EmployeeRepository.class); //getting the Repository Bean
		Employee e = new Employee(); //Creating Employee Object to set the Employee Value //Parent
		e.setEmpName("Sonu");
		
		Address a1 = new Address(); //Creating first Address Object to set the Address details //Child 1
		a1.setCity("KDP");
		a1.setState("Odisha");
		a1.setEmp(e);
		
		Address a2 = new Address(); ////Creating second Address Object to set the Address details //Child 2
		a2.setCity("SMP");
		a2.setState("Bihar");
		a2.setEmp(e);
		
		List<Address> lstAddr = Arrays.asList(a1 , a2);  //2 Addresses are converting into List Object and 
		e.setAddr(lstAddr); //setting Addresses/List into Employee
		
		emprepo.save(e); //call the save Method
//		emprepo.deleteById(1); //i want to delete the Employee table record but the Address table record also deleted bcz of 
																					               //cascade=CascadeType.ALL
		System.out.println("record Deleted . . .");
	}

}
