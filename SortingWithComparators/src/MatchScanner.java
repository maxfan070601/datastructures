import java.util.Scanner;
import java.io.File;
import java.text.SimpleDateFormat;

/* Thought Questions 
 * 1. RevComparator stores a comparator object and differs from a normal comparator in that
 * it returns a negative integer. Thus, all the comparisons from the base Comparator, which is
 * the comparator object it takes, will be put in reverse order. 
 * 
 * In the example, MyVector stores integers and the comparator used is RevComparator.
 * The scanner will read in all the integers from the input and store them in MyVector
 * of integers. Then, c, the comparator, is declared as RevComparator, which we have
 * discussed earlier returns the base Comparator but in reverse order. Thus, sorting
 * by RevComparator will, rather than return the numbers in ascending order as usual,
 * it will return in descending order. 
 *  
 * I used similar logic to this in sorting by games won and W/L.
 *  
 * 2. It may be possible to add protected data to the Comparator by writing Comparator
 * with the ability to store protected instance variables. These instance variables wouldn't
 * store comparators but rather certain modes that the comparator uses to sort by.
 * For instance, with the example given, to write the method ascending() and descending(),
 * we could create protect boolean ascending = true as our instance variable. The methods
 * ascending() and descending() would be mutator methods that change ascending to true and 
 * false, respectively. We also incorporate a getter method that returns ascending (the
 * variable).
 * 
 * Then, when writing the compare method of the comparator, we can do an if statement to check
 * whether or not ascending = true; if it is true, we don't have to modify anything and just
 * let the comparator do its work. But if it is false we just return the negative value of 
 * the comparison (as we have seen in thought question 1).
 * 
 * This logic would also work for other state information but the actual functionality
 * would all have to be implemented slightly differently. For instance, if we wanted to 
 * implement integers startIndex and endIndex for each variable in the data as state information, 
 * they would still be instance variables and the mutator methods (we can call them setStart()
 * and setEnd() would still modify startIndex and endIndex. In addition, the comparator would
 * also have to be able to do different things for different types of data, but assuming that
 * it is applied to a string, you can use toString().subString(startIndex, endIndex) to compare
 * the data just looking at the startIndex and endIndex, then use compareTo() to
 * compare the substrings.
 *  
 */

public class MatchScanner {
	public static void main(String args[]) {
		
		// creates MyVector of matches and scanner
		MyVector<Match> matches = new MyVector<Match>(); 
		Scanner s;
		
		// try scanner
		try {
			
			// put own path to CSV here e.g. /Users/Das/eclipse-workspace/SortingWithComparators/src/data.csv
			s = new Scanner(new File("/Users/joanna/eclipse-workspace/SortingWithComparators/src/data.csv"));
			String line = "";
			
			// reads lines as long as there are lines
			while (s.hasNextLine()) {
				
				// splits the line using commas
				line = s.nextLine();
            	String[] temp = line.split(",");
            	
            	// puts the first value as a date, the second as a string, third as an int, and fourth as string to be created as Match
            	SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yy");
            	matches.add(new Match(dateFormat.parse(temp[0]), temp[1], Integer.parseInt(temp[2]),temp[3]));	
            }
        } 
		
		// catches all exceptions
		catch(Exception e) {
        	e.printStackTrace();
		}
		
		// displays MyVector before sorting
		System.out.println("Before Sorting:");
		for (int i=0; i<matches.size(); i++) {
			System.out.println(matches.get(i).toString());
		}
		System.out.println("\n");
		
		// myVector starts in date order so I did a different comparator first
		// initializes an OpponentComparator that compares Matches in order of opponent alphabetically
		// then sorts matches using OpponentComparator
		System.out.println("Sort by Opponent Name:");
		OpponentComparator<Match> o = new OpponentComparator<Match>(); 
		matches.sort(o);
		for (int i=0; i<matches.size(); i++) {
			System.out.println(matches.get(i).toString());
		}
		System.out.println("\n");

		// initializes a DateComparator that compares Matches in order of date,
		// then sorts matches using DateComparator
		System.out.println("Sort by Date:");
		DateComparator<Match> d = new DateComparator<Match>();
		matches.sort(d);
		for (int i=0; i<matches.size(); i++) {
			System.out.println(matches.get(i).toString());
		}
		System.out.println("\n");

		
		// initializes a WLComparator that compares Matches by Win or Loss
		// then sorts matches using WLComparator
		System.out.println("Sort by Win/Loss:");
		WLComparator<Match> wl = new WLComparator<Match>();
		matches.sort(wl);
		for (int i=0; i<matches.size(); i++) {
			System.out.println(matches.get(i).toString());
		}
		System.out.println("\n");
		
		// initializes a GamesComparator that compares Matches in order of gamesWon
		// then sorts matches using GamesComparator
		System.out.println("Sort by Games Won:");
		GamesComparator<Match> g = new GamesComparator<Match>();
		matches.sort(g);
		for (int i=0; i<matches.size(); i++) {
			System.out.println(matches.get(i).toString());
		}
		System.out.println("\n");

		
	}
}
