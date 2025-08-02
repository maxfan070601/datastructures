import objectdraw.*;
import java.awt.Color;
public class MyDrawing extends WindowController {
	
	
	public void begin() {
		// Line l1 = new Line(0, 0, canvas.getWidth(), canvas.getHeight(), canvas);
		
		Location start = new Location(0, 0);
		Location end = new Location(canvas.getWidth(), canvas.getHeight());
		Line l2 = new Line(start, end, canvas);
		l2.setColor(Color.RED);
		FilledRect r = new FilledRect(0, 0, 50, 100, canvas);
		FilledRect r2 = new FilledRect(50, 100, 50, 100, canvas);
		}

	
	public void onMouseClick(Location l) {
		double radius = Math.random()*50+20;
		FilledOval o = new FilledOval(l, radius, radius, canvas);
		int r = (int)(Math.random()*256);
		int g = (int)(Math.random()*256);
		int b = (int)(Math.random()*256);
		Color c = new Color(r, g, b);
		o.setColor(c);
	}
	
	public static void main(String[] args) {
		MyDrawing d = new MyDrawing();
		d.startController(700, 600);
	}
	
	
	
}