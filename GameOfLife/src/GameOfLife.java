// Thought Questions
// 1. The g key activates a repeating pattern on the screen, with the top left coordinate at the place you last click.
// This pattern looks like two planes that fly back and forth, and when they approach each other,
// it sends a projectile, or a "glider", to the bottom right direction. This pattern is significant because it 
// repeats forever and the projectile would shoot off infinitely.
//
// Furthermore, it's interesting how just from some basic rules in the Game of Life, new "life" in a sense can be created,
// with new black cells spawning and dying forever. It leads me to think about if humans also sprung forth in the same way.
//
// 2. In order to make all the cells move concurrently, a new array must be created to store every single object,
// rather than if if each cell changed individually. Thus, if it were a real-time game (not adhering to the rules of
// Game of Life), the elements of the array could just be moved around without creating new 2-dimensional arrays.
// In contrast, the Game of Life requires a new two-dimensional boolean array every turn, increasing the memory usage
// with each passing turn. Thus, making all the cells change concurrently, or using the turn-based mechanic, increases
// the memory usage with each turn.
//
// 3. 
// Pros: The primary "pro" of making the Cell class responsible for FilledRect and FramedRects would be being able to
// construct each FilledRect object in the Cell class itself, rather than only including row and col. Constructing the cell
// in the Cell class would aid with many functions that we did in the grid class. For instance, getCell requires a lot more
// arithmetic to scale the dimensions of the grid to each cell, whereas if we could just use a two-dimensional array to store
// all the cells we could just call the array[row][col] to find the cell. Other methods that are also impacted to a lesser
// extent are toggle (can just toggle the cell rather than checking where it is and toggling the coordinate). All the functions
// that require matching the coordinates of the grid to the cell would be much easier if FilledRect and FramedRect could be 
// created in the cell class.
//
// Cons:
// The major con of this implementation of making the Cell class responsible for FilledRect and FramedRects would be the 
// memory usage. Since every box in the grid is a Cell object, generating that requires much more memory than in this 
// implementation, where cells are only made when toggle is called or some other function is required to change a color in
// the grid.
//
// 4. To expand the size of the array to n by n, there's 2 ways to use ArrayLists—first is a two-dimensional ArrayList
// that you add a new row or column to whenever it reaches a certain edge of the screen—if it reaches the corner,
// add a row and column. 
// 
// However, there is an alternative implementation I thought of that could be better. Rather than
// storing every Cell in the 2-dimensional, one could make just a 1-d ArrayList that stores the each Cell that is alive.
// Each generation, liveNeighbors could just check the neighbors of the alive cells, and the toggle method could just
// run through the alive cells and add the cells for the next generation in a new ArrayList, and then display them.
// This would still require generating a 2-d array to display the grid, but it would be much more memory efficient.


import java.awt.Color;
import java.awt.Container;
import javax.swing.JRootPane;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import objectdraw.*;
public class GameOfLife extends WindowController implements KeyListener {
	
	protected static final int WINDOW_SIZE = 616;
	protected static final int BOX_SIZE = 15;
	protected Cell lastToggledCell;
	
	protected Grid grid;
	
	public void begin() {
		int yoffset = 0;
		
		/* The coordinate system of the grid is thrown off slightly by
		 * the existance of the system menu bar.  The code below figures out
		 * the hight of the menu bar. The call to resize at the end of this
		 * method takes this offset into account when making the whole grid
		 * visible. 
		 */
		Container c = this;
		while(! (c instanceof JRootPane)) {
			yoffset += (int)(c.getParent().getY());
			c = c.getParent();
		}
		grid = new Grid(WINDOW_SIZE, BOX_SIZE, canvas);
        requestFocus();
        addKeyListener(this);
        canvas.addKeyListener(this);
        lastToggledCell = null;
        resize(WINDOW_SIZE, WINDOW_SIZE + yoffset);
	}
	
	public void onMousePress(Location point) {
		/* TODO: Toggle the cell that was clicked on
		 * and keep track of what cell you just 
		 * changed. 
		 */
		
		// tracks lasttoggledcell for the dragging function
		lastToggledCell = grid.getCell(point);
//		System.out.println(grid.getCell(point));
		
		// toggles
		grid.toggle(point);		
		
	}
	
	public void onMouseDrag(Location point) {
		/* TODO: Toggle the cell under the mouse if
		 * it wasn't the last cell to be toggled. 
		 */
		
		// checks if the cell isn't the last toggled, then toggles if it isn't
		if (!lastToggledCell.equals(grid.getCell(point))) {
// 			testing
//			System.out.println(lastToggledCell);
//			System.out.println(grid.getCell(point));
			grid.toggle(point);
			lastToggledCell = grid.getCell(point);
		}
	}
	
    // Required by KeyListener Interface.
    public void keyPressed(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}
    
    public void keyTyped(KeyEvent e)
    {
    	char letter = e.getKeyChar();
    	if(letter == 'g' && lastToggledCell != null) {
    		grid.gliderGun(lastToggledCell.getRow(), lastToggledCell.getCol());
    	} else if (letter == 'c') {
    		/* TODO: Clear the grid */
    		grid.clear();
    	}
    	else {
    		/* TODO: Toggle whether the grid is running */
    		grid.toggleRunning();
    	}
    }
	
    public static void main(String[] args) { 
        new GameOfLife().startController(WINDOW_SIZE, WINDOW_SIZE);
	}

}
