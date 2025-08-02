import java.awt.Color;
import objectdraw.*;

public class Shot extends ActiveObject implements Shootable {
	
	// variables and dimensions
	FilledRect shot;
	Shootable[] shootables;
	double velocity;
	private static final int WIDTH = 5;
	private static final int HEIGHT = 10;
	protected boolean living;
	private double x;
	private double y;
	private double w;
	private double h;
	DrawingCanvas c;

	// constructor for spaceship
	public Shot(double x, double y, double velocity, Shootable[] shootables, Color color, DrawingCanvas c) {
		shot = new FilledRect(x - WIDTH / 2, y, WIDTH, HEIGHT, c);
		shot.setColor(color);
		living = true;
		this.shootables = shootables;
		this.velocity = velocity;
		this.c = c;
		start();
	}
	
	// constructor for alien, marks a target (ship)
	public Shot(double x, double y, double velocity, Shootable target, Color color, DrawingCanvas canvas) {
		this(x, y, velocity, new Shootable[1], color, canvas);
		shootables[0] = target;
	}
	 // accessors
	public double getH() {
		h = shot.getHeight();
			 return h;
		}

	public double getW() {
		w = shot.getWidth();
		return w;
	}

	public double getX() {
		x = shot.getX();
		return x;
	}

	public double getY() {
		y = shot.getY();
		return y;
	}
	
	// checks living
	public boolean living() {
		return living;
	}	
			  
	// kills bullet
	public void kill(FilledRect b) {
		living = false;
	}

	// returns bullet image (FilledRect)
	public Drawable2DInterface getBody() {
		return shot;
	}
  
	// checks every shootable, kills if they overlap, target, and living
	public void checkOverlap() {
		for (int i=0; i<shootables.length; i++) {
			if (shootables[i] == null || !shootables[i].living())
				continue;
			if (shot.overlaps(shootables[i].getBody())) {
				living = false;
				shootables[i].kill(shot);
			}
		}
	}

	// deletes shot
	public void deleteShot() {
		shot.removeFromCanvas();
	}

	// run method
	public void run() {
		while (living) {
			double currentY = shot.getY();
			if (currentY > 0 && currentY < 800) {
				shot.move(0, velocity);
				checkOverlap();
			} else {
				this.kill(shot);
			}
			pause(22);
		}

		if (shot.overlaps(SpaceInvaders.background))
			shot.removeFromCanvas();
		}
	}