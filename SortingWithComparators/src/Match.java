import java.text.SimpleDateFormat;
import java.util.Date;

public class Match {
	
	// instance variables using columns from CSV
	private Date date;
	private String opponent;
	private int games;
	private String wl;
	
	// constructor, assigns inputs to instance variables
	public Match(Date d, String o, int g, String w) {
		date = d;
		opponent = o;
		games = g;
		wl = w;
	}

	// getters for comparator 
	public Date getDate() {
		return date;
	}
	
	public String getOpponent() {
		return opponent;
	}
	
	public int getGames() {
		return games;
	}
	
	public String getWL() {
		return wl;
	}
	
	// setters
	public void setDate(Date d) {
		date = d;
	}
	
	public void setOpponent(String o) {
		opponent = o;
	}
	
	public void setGames(int g) {
		games = g;
	}
	
	public void setWL(String wl) {
		this.wl = wl;
	}
	
	public String toString() {
		// uses SimpleDateFormat to keep the CSV file in MM-dd-yy order
		SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yy");
		
		// returns nicely formatted string
		return "Date: " + dateFormat.format(date) + ", Opponent: " + opponent + ", Games: " + games + ", Win/Loss: " + wl;
	}
}
