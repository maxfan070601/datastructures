import objectdraw.*;

public class Gallows {

	protected FilledRect base;
	protected FilledRect beam;
	protected FilledRect crossbeam;
	protected FilledRect rope;
	protected Man man;
	
	protected static final int BEAM_WIDTH = 10;

	
	public Gallows(double xPos, double yPos, DrawingCanvas canvas, java.awt.Image ghead, java.awt.Image gbody, java.awt.Image gal, java.awt.Image gar, java.awt.Image gll, java.awt.Image glr)
	{
		/* TODO: Initialize the instance variables that constitute the 
		 * frame of the gallows. The given (xPos, yPos) specifies the
		 * coordinates of the bottom left corner of the gallows.  
		 */
		
		// made variables for height and length in case needed to change later and for proper style
		int gallows_length = 150;
		int gallows_height = 300;
		
		// initialized the instance variables based on declared variables above
		man = new Man(xPos + BEAM_WIDTH * 16, yPos - BEAM_WIDTH * 25, canvas, ghead, gbody, gal, gar, gll, glr);
		base = new FilledRect(xPos, yPos+gallows_height, gallows_length, BEAM_WIDTH, canvas);
		beam = new FilledRect(xPos+gallows_length/3, yPos-gallows_height, BEAM_WIDTH, gallows_height*2, canvas);
		crossbeam = new FilledRect(xPos+gallows_length/3, yPos-gallows_height, 2*gallows_length/3+10*BEAM_WIDTH, BEAM_WIDTH, canvas);
		rope = new FilledRect(xPos+BEAM_WIDTH*24, yPos-gallows_height, BEAM_WIDTH, gallows_height-BEAM_WIDTH*25, canvas);
	}
	
	public void hang() {
		
		// hangs man
		man.hang();
	}
	
	public boolean isAlive() {
		
		// written in man class
		return man.isAlive();
	}
	
	public void clear() {
		/* TODO: Hide all of the elements of the 
		 * gallows, and clear the man.
		 */
		
		// hides all of the elements and clears man
		base.hide();
		beam.hide();
		crossbeam.hide();
		rope.hide();
		man.clear();
	}
}
