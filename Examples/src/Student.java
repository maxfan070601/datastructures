
public class Student {
	
	// Constants
	public static final String SCHOOL_NAME = "Groton";
	
	// Instance Variables
	private String firstName;
	private String lastName;
	private int form;
	private double gpa;
	
	// Constructors
	public Student(String first, String last, int form, double gpa) {
		this.firstName = first;
		this.lastName = last;
		this.form = form;
		this.gpa = gpa;
	}
	public Student(String first, String last, int form) {
		this(first, last, form, 100);
	}

	// Default Constructor
	public Student() {
		this("Endicott", "Peabody", 6, 100);
	}
	
	// Accessor Method
	public String getName() {
		return firstName + " " + lastName;
	}
	
	// Mutator Method
	public void setFirstName(String first) {
		firstName = first;
	}
	
	// Other Methods
	public String toString() {
		return "Name: "+ firstName
				+"\nForm: "+form
				+"\nGPA: "+gpa
				+ "\nSchool: " + SCHOOL_NAME;
	}
	
	public static String getSchool() {
		return SCHOOL_NAME;
		//return firstName;
	}
	
	public static void main(String[] args) {
		System.out.println(Student.getSchool());
		Student s1 = new Student("Max", "Fan", 5, 99);
		System.out.println(s1);
		System.out.println();
		Student s2 = new Prefect("Alex", "Ma", 6);
		System.out.println(s2);
	}

}