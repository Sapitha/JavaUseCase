package UseCase;

public class HospitalApp {
	public static void main(String[] args) { 
		Patient p1 = new Patient(301, "Arun", "Fever"); 
		p1.displayPatient(); 
		p1.admit(); 
		p1.displayPatient(); 
		p1.discharge(); 
	p1.displayPatient(); 
	}
}
