
public class Prefect extends Student implements Authority {
	private int restrictionsGiven;
	public Prefect(String first, String last, int form) {
		super(first, last, form, 100);
		restrictionsGiven = 0;
	}
	public void giveRestriction(Student s) {
		restrictionsGiven++;
		System.out.println(s.getName() + " is on restriction tonight.");
	}
	public String toString() {
		return super.toString() + "\nPrefect\nRestrictions Given:"+
									restrictionsGiven;
	}
}
