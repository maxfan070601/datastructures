/* Thought Questions
 * 1. 
 * program A: O(n) = 2^n/1000
 * program B: O(n) = 1000*n^2
 * 		
 * In order to find the values of N where program A takes less time than program B,
 * we can set the time complexities equal to each other and find where they intersect.
 * N thus has three values: n=-0.001, 0.001, and 29.7181. We can disregard the negative
 * value because time complexity cannot be negative, and we can also disregard 0.001
 * because it is such a small number and we generally only look at time complexity 
 * on a larger scale. Then, we find from ~0-29.7181, which time complexity is greater,
 * and we know the other is greater from 29.7181 and beyond. 
 * 
 * I plugged in n = 10 and found that program A's time complexity was 2^10/1000, or 1.024,
 * and program B's time complexity is 1000*2^2, or 4000. Thus, For n < 30 (the nearest
 * integer), program A takes less time than program B.
 * 
 * 2. 
 * In Java, string are essentially stored as character arrays. Thus, when String a
 * and String b are used as parameters for making a new string, performing a = a + 2b
 * has a time complexity of O(a + 2b). The function would have to read every element
 * in a and b, then add every element from b onto the end of a. However, since the coefficient
 * before a time complexity doesn't matter, we can simplify the time complexity to O(a + b).
 * 
 * 3.
 * public int binary(int i) {
 * 
 * 		// base case 
 * 		if (i == 0) {
 * 			return 0;
 * 
 *		// return the first digit and then recursively call binary for the remaining digits in the number
 * 		} else  {
 * 			return i % 2 + 10 * binary(i/2);
 *    	}
 */


import java.awt.*;
import objectdraw.*;

public class ComplexTriangleDoodle implements TriangleDoodle {
	
	// triangle lines
	private Line line1;
	private Line line2;
	private Line line3;
	
	// recursive triangles
	// interface can store ComplexTriangleDoodle or EmptyTriangleDoodle here
	private TriangleDoodle triangle1;
	private TriangleDoodle triangle2; 
	private TriangleDoodle triangle3; 
	
	// constructor
	// corner1 is bottom left corner, corner2 is bottom right, corner3 is top middle
	public ComplexTriangleDoodle(Location corner1, Location corner2, Location corner3, Color color, DrawingCanvas canvas) {
		
		// generates triangle lines
		line1 = new Line(corner1, corner2, canvas); 
		line2 = new Line(corner2, corner3, canvas); 
		line3 = new Line(corner3, corner1, canvas); 
		
		// extension: sets the triangle to the designated color
		line1.setColor(color);
		line2.setColor(color);
		line3.setColor(color);
		
		// notation: midpointxy = midpoint between corner x and corner y
		// returns the midpoint of the 3 sides in the triangle by taking the average value of the two points
		Location midpoint12 = new Location ((corner1.getX() + corner2.getX())/2, (corner1.getY() + corner2.getY())/2);
		Location midpoint23 = new Location ((corner2.getX() + corner3.getX())/2, (corner2.getY() + corner3.getY())/2);
		Location midpoint31 = new Location ((corner3.getX() + corner1.getX())/2, (corner3.getY() + corner1.getY())/2);

		// checks if the distance between objects is > 6
		if ((int) corner1.distanceTo(corner2) >= 6 && (int) corner2.distanceTo(corner3) >= 6 && (int) corner3.distanceTo(corner1) >= 6) {
			// recursively generates 3 triangles
			// extension: 3 different color triangles
			triangle1 = new ComplexTriangleDoodle(corner1, midpoint31, midpoint12, Color.red ,canvas);
			triangle2 = new ComplexTriangleDoodle(midpoint12, corner2, midpoint23, Color.green, canvas);
			triangle3 = new ComplexTriangleDoodle(midpoint23, midpoint31, corner3, Color.blue, canvas);
		}
		
		else {
			// sets triangles to empty triangle doodles
			triangle1 = new EmptyTriangleDoodle(); 
			triangle2 = new EmptyTriangleDoodle(); 
			triangle3 = new EmptyTriangleDoodle(); 
		}
	}
	
	public void move(double dx, double dy) {
		
		// moves triangle lines
		line1.move(dx, dy);
		line2.move(dx, dy);
		line3.move(dx, dy);
		
		// moves recursively generated triangle lines
		triangle1.move(dx, dy);
		triangle2.move(dx, dy);
		triangle3.move(dx, dy);
	}
	

}
