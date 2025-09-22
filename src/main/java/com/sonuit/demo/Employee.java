package com.sonuit.demo;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity // Represent the class as a entity class
public class Employee {
	@Id // to represent the column as primary Key
	@GeneratedValue(strategy = GenerationType.IDENTITY) //Auto_increment the primary key value automatically by JPA dont set Manually
	@Column(name="emp_id") //to create the column name in the table which map with empId
	private Integer empId;
	private String empName;

	@OneToMany(mappedBy = "emp", cascade = CascadeType.ALL) // Relationship between Employee and Address that is OneToMany
	// the mappedBy will represent the Address are belongs to which Employee (private Employee emp;)
	// cascade=CascadeType.ALL that means whatever the operation i do on the parent i want to propagate the operation on child records also
	// that means when i delete parent record i want child record also deleted thats why i set cascade=CascadeType.ALL
	private List<Address> addr; // To represent One Employee can have list of Addresses

	//getters and Setters & toString()
	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public List<Address> getAddr() {
		return addr;
	}

	public void setAddr(List<Address> addr) {
		this.addr = addr;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", addr=" + addr + "]";
	}
	
	
}
