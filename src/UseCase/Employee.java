package UseCase;
import java.util.Objects;

class Employee {
	   private int empId;
	   private String empName;
	   private String department;
	   private double salary;
	  
	   public Employee(int empId, String empName, String department, double salary) {
	       this.empId = empId;
	       this.empName = empName;
	       this.department = department;
	       this.salary = salary;
	   }
	  
	   public int getEmpId() {
	       return empId;
	   }
	   public String getEmpName() {
	       return empName;
	   }
	   public String getDepartment() {
	       return department;
	   }
	   public double getSalary() {
	       return salary;
	   }
	   @Override
	   public boolean equals(Object o) {
	       if (this == o) return true;
	       if (!(o instanceof Employee)) return false;
	       Employee emp = (Employee) o;
	       return empId == emp.empId;
	   }
	   @Override
	   public int hashCode() {
	       return Objects.hash(empId);
	   }
	}
	