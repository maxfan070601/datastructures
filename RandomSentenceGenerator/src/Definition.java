import java.util.*;

public class Definition {
	private ArrayList<Vector<String>> productions;
	
	public Definition() {
		this.productions = new ArrayList<>();
	}
	
	public void add(Vector<String> production) {
		productions.add(production);
	}
	
	public Vector<String> getRandom() {
		int index = (int) (Math.random() * productions.size());
		return productions.get(index);
	}
	
	public String toString() {
		return productions.toString();
	}
}
