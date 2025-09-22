package com.sonuit.demo;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity //Represent the class as a entity class
public class Address {
	@Id //to represent the column as primary Key
	@GeneratedValue(strategy=GenerationType.IDENTITY) //Auto_increment the primary key value automatically by JPA dont set Manually
	private Integer addrId;
	private String state;
	private String city;
	
	@ManyToOne //relationship between Address and Employee is ManyToOne means multiple address belongs to one Employee
	@JoinColumn(name="emp_id") //@JoinColumn what is the foreign key in the Address table,in Address table the "emp_id" as foreign key 
	//Employee table primary key column("emp_id") will represented as foreign key in the Address table(@JoinColumn(name="emp_id"))
	//every Address will have a Employee id (emp_id) to represent this Address Belongs to Which Employee
	private Employee emp; //multiple addresses belongs to one employee
	
	//Getters and Setters & toString()
	public Integer getAddrId() {
		return addrId;
	}

	public void setAddrId(Integer addrId) {
		this.addrId = addrId;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Employee getEmp() {
		return emp;
	}

	public void setEmp(Employee emp) {
		this.emp = emp;
	}

	@Override
	public String toString() {
		return "Address [addrId=" + addrId + ", state=" + state + ", city=" + city + ", emp=" + emp + "]";
	}
	
	
}
