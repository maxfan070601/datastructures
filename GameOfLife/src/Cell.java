
public class Cell {

	protected int row;
	protected int col;
	
	/* TODO: Initialize instance variables */
	public Cell(int row, int col) {
		this.row = row;
		this.col = col;
	}
	
	/* TODO: Write the following accessor methods */
	public int getRow() {
		
		// returns the row
		return row;
	}
	
	public int getCol() {
		
		// returns the col
		return col;
	}
	
	/* @returns true if o is a Cell and o has the same
	 * row and col as the current cell
	 * Hint: Recall that java has an instanceof keyword
	 */
	public boolean equals(Object o) {
		if (o instanceof Cell) {
			// casts o as a cell and compares their rows and cols if o is a cell
			Cell c = (Cell) o;
			return (c.getRow() == row && c.getCol() == col);
		}
		
		// if o is not a cell (and thus doesn't have a row or column) returns false
		return false;
	}
	
	public static void main(String args) {
		
		// tester method
		Cell c = new Cell(0, 0);
		System.out.println(c.getRow());
	}
}
