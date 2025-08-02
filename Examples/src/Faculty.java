
public class Faculty implements Authority {
	private String name;
	public Faculty(String name) {
		this.name = name;
	}
	
	public void giveRestriction(Student s) {
		System.out.println(s.getName() + " is on restriction tonight.");
	}
}
