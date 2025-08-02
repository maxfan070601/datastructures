import java.util.*;
import structure.*;
/**
 * This module includes the functions necessary to keep track of the creatures
 * in a two-dimensional world. In order for the design to be general, the
 * interface adopts the following design:
 * <p>1. The contents are unspecified objects.
 * <p>2. The dimensions of the world array are specified by the client. <p>
 * There are many ways to implement this structure. HINT:
 * look at the structure.Matrix class. You should need to add no more than 
 * about ten lines of code to this file.
 */

public class World<E>
{
	/**
	 * This function creates a new world consisting of width 
	 * columns and height rows, each of which is numbered beginning at 0. 
	 * A newly created world contains no objects.
	 * @param w The width of the world that is to be created
	 * @param h The height of the world that is to be created
	 * @pre w > 0
	 * @pre h > 0
	 */
	
	protected Matrix worldGrid;
	
	// constructor, makes a grid with width w and length h
	public World(int w, int h)  {
		// size needs to be positive
		Assert.pre(w > 0 && h > 0, "Size not positive");
		worldGrid = new Matrix(w, h);
	}

	/**
	 * Returns the height of the world.
	 */
	public int height() {
		return worldGrid.height();
	}

	/**
	 * Returns the width of the world.
	 */
	public int width() {
		return worldGrid.width();
	}

	/**
	 * Returns whether pos is in the world or not. 
	 * @pre pos is a non-null position. 
	 * @post returns true if pos is an (x,y) location in the bounds of
	 *       the board.
	 */
	boolean inRange(Position pos)  {
		// compares x and y to worldGrid's width and height
		return (pos.getX()>=0 && pos.getX()<worldGrid.width()) && (pos.getY()>=0 && pos.getY()<worldGrid.height());
	}

	/**
	 * Sets a position on the board to contain c.
	 * @param c The object that is to be added
	 * @param pos Where c is to be added
	 * @pre pos is a non-null position on the board.
	 */
	
	public void set(Position pos, E c) {
		
		// checks if x and y are in range
		Assert.pre(pos.x >= 0, "X out of range");
		Assert.pre(pos.y >= 0, "Y out of range");
		
		// sets worldGrid using 
		worldGrid.set(pos.getX(), pos.getY(), c);
	}

	/**
	 * Return the contents of a position on the board. 
	 * @pre pos is a non-null position on the board.
	 */
	
	// gets the object at (x, y) using getx and gety from pos class
	public E get(Position pos) {
		Assert.pre(pos.x >= 0, "X out of range");
		Assert.pre(pos.y >= 0, "Y out of range");
		return (E) worldGrid.get(pos.getX(), pos.getY());
	}
	
	public static void main(String args[]) {
		World<String> world = new World<String>(10, 10);
		
		// checks height and width
		if (world.height() != 10) {
			System.out.println("Height function not working");
		} 
		else {
			System.out.println("Height test passed.");
		}
		if (world.width() != 10) {
			System.out.println("Width function not working");
		} 
		else {
			System.out.println("Width test passed.");
		}
		
		
		// checks inrange (5 should be in, 20 out)
		Position p = new Position(5, 5);
		Position p2 = new Position(20, 20);
		if (world.inRange(p) == false) {
			System.out.println("inRange not detecting range in bounds");
		}
		else {
			System.out.println("inRange for elements in range passed.");
		}
		if (world.inRange(p2) == true) {
			System.out.println("inRange not flagging range out of bounds");
		}
		else {
			System.out.println("inRange for elements not in range passed.");
		}
		
		
		// checks set
		String s = "hi";
		world.set(p, s);
		
		// checks get, should return "hi"
		if (!world.get(p).equals(s)) {
			System.out.println("Set/get method not working");
		}
		else {
			System.out.println("Set and get tests passed.");
		}
		
	}

}
