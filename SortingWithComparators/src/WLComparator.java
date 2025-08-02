import java.util.Comparator;

public class WLComparator<T> implements Comparator<T> {
	
	public int compare(T a, T b) {
		Match m1 = (Match) a;
		Match m2 = (Match) b;
		
		// negative because W > L, needs to return W first before L
		return -(m1.getWL().compareTo(m2.getWL()));
	}

}
