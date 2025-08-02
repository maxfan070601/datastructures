import java.util.Comparator;

public class OpponentComparator<T> implements Comparator<T> {
	
	public int compare(T a, T b) {
		Match m1 = (Match) a;
		Match m2 = (Match) b;
		
		// uses built-in String compareTo method
		return m1.getOpponent().compareTo(m2.getOpponent());
	}

}
