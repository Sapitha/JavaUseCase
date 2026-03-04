package UseCase;

public class Patient {
	private int patientId;
	private String name; 
	private String disease; 
	private boolean admitted;
	public Patient(int patientId, String name, String disease) { 
		this.patientId = patientId; 
		this.name = name; 
		this.disease = disease; 
		this.admitted = false; 
		} 
	public void admit() { 
			admitted = true; 
			System.out.println(name + " admitted for " + disease); 
			} public void discharge() { admitted = false; 
			System.out.println(name + " discharged."); 
			} public void displayPatient() { 
				System.out.println("Patient ID: " + patientId); 
				System.out.println("Name: " + name); 
				System.out.println("Disease: " + disease); 
	System.out.println("Admitted: " + admitted); 
	}

}
