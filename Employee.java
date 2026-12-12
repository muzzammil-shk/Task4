package array;

import java.util.Scanner;

public class Employee {
	private String employeeName;
	private int employeeId;
	private int employeeAge;
	private double salary;
	
	private static Employee em[] = new Employee[3];
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Employee(String employeeName, int employeeId, int employeeAge, double salary) {
		super();
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.employeeAge = employeeAge;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [employeeName=" + employeeName + ", employeeId=" + employeeId + ", employeeAge=" + employeeAge
				+ ", salary=" + salary + "]";
	}

	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public int getEmployeeAge() {
		return employeeAge;
	}
	public void setEmployeeAge(int employeeAge) {
		this.employeeAge = employeeAge;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public static void enterEmployeeData() {
		for(int i = 0; i < em.length; i++) {
			em[i] = new Employee();
			em[i].acceptEmployeeData();
		}
	}
	
	public static void sortEmployeeBySalaray() {
		for(int i = 0; i < em.length; i++) {
			for(int j = i + 1; j < em.length; j++) {
				if(em[i].getSalary() > em[j].getSalary()) {
					Employee emp = em[i];
					em[i] = em[j];
					em[j] = emp;
				}
			}
		}
	}
	
	public static void displayEmployeeData() {
		int i = 0;
		while(i < em.length) {
//			em[i].showEmployeeData();
			System.out.println(em[i]);
			i++;
		}
	}
	
	public void acceptEmployeeData() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Employee Name:-");
		setEmployeeName(sc.nextLine());
		
		System.out.println("Enter Employee Id:-");
		setEmployeeId(sc.nextInt());
		
		System.out.println("Enter Employee Age:-");
		setEmployeeAge(sc.nextInt());
		
		System.out.println("Enter Employee Salaray:-");
		setSalary(sc.nextDouble());
	}
	
	public void showEmployeeData() {
		System.out.println("Employee Id:-"+getEmployeeId());
		System.out.println("Employee Name:-"+getEmployeeName());
		System.out.println("Employee Age:-"+getEmployeeAge());
		System.out.println("Employee Salaray:-"+getSalary());
	}
}
