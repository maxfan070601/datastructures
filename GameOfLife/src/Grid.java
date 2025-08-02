import java.awt.Color;
import objectdraw.*;

public class Grid extends ActiveObject {

	protected FilledRect[][] grid;
	protected FramedRect[][] borders;
	protected int box_size;
	protected boolean running;
	protected static final int XOFFSET=8;
	protected static final int YOFFSET=8;
	
	public Grid(int window_size, int box_size, DrawingCanvas canvas) {
		this.box_size = box_size;
		grid = new FilledRect[(window_size-2*YOFFSET)/box_size][(window_size-2*XOFFSET)/box_size];
		borders = new FramedRect[(window_size-2*YOFFSET)/box_size][(window_size-2*XOFFSET)/box_size];
		for(int row=0; row<grid.length; row++) {
			for(int col=0; col<grid[0].length; col++) {
				grid[row][col] = new FilledRect(col*box_size+XOFFSET, row*box_size+YOFFSET, box_size, box_size, canvas);
				grid[row][col].setColor(Color.WHITE);
				borders[row][col] = new FramedRect(col*box_size+XOFFSET, row*box_size+YOFFSET, box_size, box_size, canvas);
			}
		}
		running = false;
    	this.start();
	}
	
	/* TODO: Update this method to return the cell in which the
	 * given point resides. 
	 */
	public Cell getCell(Location point) {
		
		// checks if the coordinate is within the grid
		if (point.getX() >= XOFFSET && point.getX() <= (double) (XOFFSET + grid[0].length * box_size) && point.getY() >= YOFFSET && point.getY() <= (double) (YOFFSET + grid.length * box_size)) {
			
			// finds row and col from the point
			int row = (int) ((point.getY() - YOFFSET) / (double) box_size);
			int col = (int) ((point.getX() - XOFFSET) / (double) box_size);
			// testing
//			System.out.println("row is: " + row + "col is: " + col);
			
			// gets cell at the point
			return new Cell(row, col);

		}
		return null;
	}
	
	/* TODO: Update this method to make a black cell white or a 
	 * white cell black.  Also return the cell that you toggled. 
	 */
	
	public Cell toggle(Location point) {
		Cell c = this.getCell(point);
		
		// calls second toggle method below, converts the given location to a point and toggles it
		this.toggle(c.getRow(), c.getCol());
		return c;
	}
	
	/* TODO: Given a row and column in the grid, switch the
	 * color of the cell at that position. 
	 */
	public void toggle(int row, int col) {
		
		// changes color to white if black and black if white
		if (row >= 0 && col >= 0 && row < grid.length && col < grid[0].length) {
			if (grid[row][col].getColor() == Color.WHITE) {
				grid[row][col].setColor(Color.BLACK);
			} 
			else {
				grid[row][col].setColor(Color.WHITE);
			}
		}
	}
	
	public void toggleRunning() {
		
		// toggles whether it is running or not
		running = !running;
	}
	
	/* TODO: Return true if the cell at the given row and col is alive.
	 * NB: row and col may be values that are outside the grid. 
	 * Cells outside the grid are not alive. 
	 */
	protected boolean isAlive(int row, int col) {
		
		// checks if the cell is in the grid and is black
		if (row >= 0 && col >= 0 && row < grid.length && col < grid[0].length) {
			if (grid[row][col].getColor() == Color.BLACK) {
				return true;
			}
		}
		return false;
	}
	
	/* TODO: Return the number of alive cells that are adjacent
	 * to the given row and col. 
	 */
	
	// loops through all the neighbors 
	protected int liveNeighbors(int row, int col) {
		int liveNeighbors = 0;
		for(int i = -1; i < 2; i++) {
            for(int j = -1; j < 2; j++) {
            	
            	// isalive accounts for whether it's in the board
            	// also doesn't count itself in liveneighbors 
            	if (isAlive(row + i, col + j) && (i != 0 || j != 0)) {
            		liveNeighbors++;
            	}
            }
        }
		return liveNeighbors;
	}
	
	
	/* TODO: Set all of the cells in the grid to WHITE/off/dead
	 */
	public void clear() {
		// nested for loops to set each cell in whole grid to white
		for(int i = 0; i < grid.length; i++) {
			for(int j = 0; j < grid[0].length; j++) {
				grid[i][j].setColor(Color.WHITE);
			}
		}
	}
	
	/* TODO: Set a given cell to BLACK/alive/on if it is within
	 * the grid. 
	 */
	
	private void on(int row, int col) {
		// sets the color at that certain coordinate to black if it's in the grid
		if (row >= 0 && col >= 0 && row < grid.length && col < grid[0].length) {
			grid[row][col].setColor(Color.BLACK);
		}
	}
	
	/* Mystery method.  Figure out when it gets used and why it's 
	 * interesting.  
	 */
	
	// mystery method: activates when you press g key, generates 2 gliders shooting
	// a projectile to the bottom right (more in thought questions)
	public void gliderGun(int row, int col) {
		on(row,col);
		on(row,col+1);
		on(row+1,col);
		on(row+1,col+1);
		on(row,col+10);
		on(row+1,col+10);
		on(row+2,col+10);
		on(row+3,col+11);
		on(row-1,col+11);
		on(row-2,col+12);
		on(row-2,col+13);
		on(row+4,col+12);
		on(row+4,col+13);
		on(row+1,col+14);
		on(row-1,col+15);
		on(row+3,col+15);
		on(row,col+16);
		on(row+1,col+16);
		on(row+2,col+16);
		on(row+1,col+17);
		on(row,col+20);
		on(row,col+21);
		on(row-1,col+20);
		on(row-1,col+21);
		on(row-2,col+20);
		on(row-2,col+21);
		on(row-3,col+22);
		on(row+1,col+22);
		on(row-3,col+24);
		on(row+1,col+24);
		on(row-4,col+24);
		on(row+2,col+24);
		on(row-1,col+34);
		on(row-2,col+34);
		on(row-1,col+35);
		on(row-2,col+35);

	}
	
	public void run() {
		while(true) {
			if(running) {
				// TODO:  Insert the logic to play the Game of Life
				
				// 2-dimensional boolean array for next generation, true means toggle, false stays
				boolean[][] next = new boolean[grid.length][grid[0].length];
				
				// loops through whole array
				for(int i = 0; i < grid.length; i++) {
					for(int j = 0; j < grid[0].length; j++) {
						int liveNeighbors = this.liveNeighbors(i, j);
						
						// toggle if it's alive and there's too many or too few neighbors (over/underpopulation)
						if (isAlive(i, j) && (liveNeighbors >= 4 || liveNeighbors <= 1)) {
							next[i][j] = true;
						}
						// / toggle if it's not alive and there's 3 neighbors (reproduction)
						else if (!isAlive(i, j) && liveNeighbors == 3) {
							next[i][j] = true;
						}
					}
				}
				
				// goes through and toggles the ones marked true
				for (int row = 0; row < next.length; row++) {
					for (int col = 0; col < next[0].length; col++) {
						if (next[row][col] == true) {
							toggle(row, col);
						}
						else {
							
						}
					}
				}
			}
			pause(100);	
		}
	}
}
