import java.awt.*;
import objectdraw.*;

public class VariegatedStairs implements StairInterface {
	
	// current square
	private FilledRect square;
	
	// recursive squares
	// interface can store VariegatedStairs or EmptyStairs here
	private StairInterface s1;
	private StairInterface s2;
	private Color c;
	
	// constructor
	// corner is top left corner, edge is length of edge of square, colorNum is the RGB value
	public VariegatedStairs(Location corner, double edge, int colorNum, DrawingCanvas canvas) {
		
		square = new FilledRect(corner, edge, edge, canvas); 
		c = new Color(colorNum, colorNum, 255);
		square.setColor(c);
		
		// sets top left corner of next recursive squares
		Location corner1 = new Location(corner.getX() + edge, corner.getY() + edge/2);
		Location corner2 = new Location(corner.getX(), corner.getY() - edge/2);
		
		// checks pixel length not less than 3, then generates
		if (!(edge < 3)) {
			
			// generates new stairs
			// extension: sets new squares to new color (colorNum-30)
			s1 = new VariegatedStairs(corner1, edge/2, colorNum-30, canvas);
			s2 = new VariegatedStairs(corner2, edge/2, colorNum-30, canvas); 
		}
		else {
			
			// sets squares to empty squares
			s1 = new EmptyStairs(); 
			s2 = new EmptyStairs(); 
		}
	}
	
	public void move(double dx, double dy) {
		
		// moves square
		square.move(dx, dy);
		
		// moves recursive squares 
		s1.move(dx, dy);
		s2.move(dx, dy);
	}
	
	
}
