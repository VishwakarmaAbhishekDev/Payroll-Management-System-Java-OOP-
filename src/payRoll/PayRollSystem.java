package payRoll;

import java.util.ArrayList;

abstract class Employee{
	
	private int id;
	private String name;
	private String department;
	private String jobType;
	
	public Employee(int id, String name, String department, String jobType) {
		
		this.id = id;
		this.name = name;
		this.department = department;
		this.jobType = jobType;
		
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

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}
	
	public abstract double salary();
	
	public String toString() {
		
		return "[id "+id+" name "+name+" department "+department+" jobType "+jobType+"]";
		
	}
	
	
}

class FullTime extends Employee{
	
	double salary;
	
	FullTime(int id, String name, String department, String jobType, double salary){
		
		super(id, name, department, jobType);
		
		this.salary = salary;
		
	}

	@Override
	public double salary() {
		return salary;
	}
	
	
}

class PartTime extends Employee{
	
	int houreWork;
	int hourePay;
	
	
	PartTime(int id, String name, String department, String jobType, int houreWork, int hourePay){
		
		super(id, name, department, jobType);
		
		this.houreWork = houreWork;
		this.hourePay = hourePay;
		
	}


	@Override
	public double salary() {
		return houreWork * hourePay;
	}

	
}

class PayRoll{
	
	ArrayList<Employee> empPay;
	
	public PayRoll() {
		empPay = new ArrayList<Employee>();
	}
	
	
	public void addEmployee(Employee emp) {
		
		empPay.add(emp);
		
	}
	
	
	public void deleteEmp(int id) {
		
		Employee emp = null;
		
		for(Employee emp1 : empPay) {
			
			if(emp1.getId() == id) {
				
				emp = emp1;
				break;
				
			}
			
		}
		
		if(emp != null) {
			
			empPay.remove(emp);
			
		}
		
	}
	
	public void display() {
		
		for(Employee emp : empPay) {
			
			System.out.println(emp);
			
		}
		
	}

	
}



public class PayRollSystem {
	
	public static void main(String[] args) {
		
		PayRoll pr = new PayRoll();
		FullTime ft = new FullTime(14, "rohan", "IT", "FULLtYP", 70000.00);
		PartTime pt = new PartTime(10, "aakash", "support", "PartTime", 5, 250);
		
		pr.addEmployee(ft);
		pr.addEmployee(pt);
		pr.display();
		pr.deleteEmp(10);
		pr.display();
	}

}
