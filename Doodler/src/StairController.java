import objectdraw.*;
import java.awt.Color;

public class StairController extends WindowController {

	private StairInterface doodle;
	private Location current;
	
	public void begin() {
		Location l = new Location(100, 100);
		doodle = new VariegatedStairs(l, 256, 240, canvas);
		resize(800,800);	
	}
	
	public void onMousePress(Location l) {
		current = l;
	}
	
	public void onMouseDrag(Location l) {
		double dx = l.getX() - current.getX();
		double dy = l.getY() - current.getY();
		doodle.move(dx, dy);
		current = l;
	}
	
	public static void main(String[] args) { 
		
		// starts stair controller
        new StairController().startController(1000, 1000); 
	}
}
