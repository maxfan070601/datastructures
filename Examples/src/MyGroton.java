
public class MyGroton {
	public static void main(String[]args) {
		System.out.println(Student.getSchool());
		Student s1 = new Student("Max", "Fan", 5, 99);
		System.out.println(s1);
		Prefect s2 = new Prefect("Alex", "Ma", 6);
		//((Prefect)s2).giveRestriction(s1);
		System.out.println(s2);
		
		Prefect s3 = new Prefect("Georgia", "Martin", 6);
//		Student[] students = new Student[3];
//		students[0] = s1;
//		students[1] = s2;
//		students[2] = s3;
		
		System.out.println("\nList of Prefects:");
		Student[] students = {s1, s2, s3};
		Faculty f = new Faculty("Mr. Gnozzio");
		Authority[] a = {s2, s3, f};
		
		
		for (Authority af : a) {
			af.giveRestriction(s1);
		}
		for (int i=0; i<10; i++) {
			System.out.println("Number: ");
			
		}
//		for(int i=0; i<students.length; i++) {
//			Student s = students[i];
//			System.out.println(s.getName());
//		}
//		for (Student s : students) {
//			if (s instanceof Prefect) {
//				System.out.println(s.getName());
//			}
//		}
		
//		double a = 3.75;
//		int b = 2;
//		int c = (int) a;
//		System.out.println(c);
//		System.out.println((int)a);
		
		
	}
}
