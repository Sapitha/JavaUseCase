package UseCase;

public class EmpMain {
	 public static void main(String[] args) {
	EmployeeService service = new EmployeeService();
	 
	Employee e1 = new  Employee(101, "Thanu", "Java", 45000);

	Employee e2 = new  Employee(101, "Abi", "Python", 40000);

	Employee e3 = new  Employee(103, "Usha", "Finance", 50000);

    service.addEmployee(e1);

    service.addEmployee(e2);

    service.addEmployee(e3);

    System.out.println("Employee Details:");

    service.displayEmployees();
}
}
