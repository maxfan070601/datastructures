import java.util.Comparator;

public class GamesComparator<T> implements Comparator<T> {
	
	public int compare(T a, T b) {
		Match m1 = (Match) a;
		Match m2 = (Match) b;
		
		// returns the negative difference between the two sorts
		// will sort from maximum to minimum
		return -(m1.getGames() - m2.getGames());
	}

}
