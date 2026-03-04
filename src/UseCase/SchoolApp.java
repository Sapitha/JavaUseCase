package UseCase;


public class SchoolApp {
	public static void main(String[] args) { 
		Student s1 = new Student(401, "Priya", "A"); 
		s1.displayStudent(); 
		s1.updateGrade("A+"); 
		s1.displayStudent(); 
		} 
}
