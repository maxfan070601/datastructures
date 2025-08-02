import java.util.Comparator;

public class DateComparator<T> implements Comparator<T> {
	
	public int compare(T a, T b) {
		Match m1 = (Match) a;
		Match m2 = (Match) b;
		
		// uses built-in String compareTo method
		return m1.getDate().compareTo(m2.getDate());
	}

}
