import objectdraw.*;

public class Bullet extends ActiveObject {
	
	protected double xVel;
	protected double yVel;
	protected FilledOval o;
	protected DrawingCanvas c;
	protected FilledRect t;
	
	public Bullet(double x, double y, FilledRect t, DrawingCanvas c) {
		xVel = Math.random();
		if (Math.random() > 0.5) {
			xVel *= -1;
		}
		yVel = Math.random();
		if (Math.random() > 0.5) {
			yVel *= -1;
		}
		o = new FilledOval(x, y, 20, 20, c);
		this.c = c;
		this.t = t;
		start();
	}
	
	public void run() {
		while(o.getX() >= -o.getWidth() && o.getX() <= c.getWidth() && o.getY() >= -o.getWidth() && o.getY() <= c.getHeight()) {
			o.move(xVel,  yVel);
			if (o.overlaps(t)) {
				t.hide();
			}
			pause(10);
		}
		o.removeFromCanvas();
	}
}
