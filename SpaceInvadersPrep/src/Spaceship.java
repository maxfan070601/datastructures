import objectdraw.*;
import java.awt.Image;

public class Spaceship extends ActiveObject {
	
	protected VisibleImage vi;
	protected DrawingCanvas c;
	protected FilledRect t;
	
	public Spaceship(Image i, double x, double y, double h, double w, FilledRect t, DrawingCanvas c) {
		this.c = c;
		this.t = t;
		vi = new VisibleImage(i, x, y, h, w, c);
		start();
	}
	
	public void setTarget(FilledRect t) {
			this.t = t;
			start();
	}
	
	public void run() {
		while(true) {
			double x = Math.random()*c.getWidth();
			double y = Math.random()*c.getHeight();
			Bullet b = new Bullet(vi.getX(), vi.getY(), t, c);
			vi.moveTo(x, y);
			pause(1000);
		}
		
	}
}
