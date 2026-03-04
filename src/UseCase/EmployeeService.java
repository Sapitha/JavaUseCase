package UseCase;
import java.util.*;
	public class EmployeeService {
	 
	    private Set<Employee> employeeSet = new HashSet<>();
	    public void addEmployee(Employee emp) {
	 
	        employeeSet.add(emp);
	 
	    }
	    
	    public void displayEmployees() {
	    for ( Employee emp : employeeSet) {
	    System.out.println(emp.getEmpId() + " " + emp.getEmpName() + "  " + emp.getDepartment() + "  " + emp.getSalary());
	 
	        }
	 
	    }
	 
	}

