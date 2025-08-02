import objectdraw.*;

public interface Shootable {
	
	// accessor methods 
	public double getX();
	public double getY();
	public double getW();
	public double getH();
	
	// kills object
	public void kill(FilledRect shotRect);
	
	// checks if objects are living
	public boolean living();
	
	// used to check overlap
	public Drawable2DInterface getBody();
}