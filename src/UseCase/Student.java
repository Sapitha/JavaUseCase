package UseCase;

public class Student {
	private int rollNo;
    private String name;
    private String grade;

    public Student(int rollNo, String name, String grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.grade = grade;
    }

    public void updateGrade(String newGrade) {
        grade = newGrade;
        System.out.println("Grade updated for " + name + ": " + grade);
    }

    public void displayStudent() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }

}
