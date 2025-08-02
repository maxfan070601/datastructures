import objectdraw.*;
import java.awt.*;
import java.util.*;

public class Spaceship extends ActiveObject implements Shootable {
	
	// dimensions and sizes
	private double x;
	private double y;
	private double w;
	private double h;
	private static final int SHIP_WIDTH = 50;
	private static final int SHIP_HEIGHT = 50;
	private static final int V = 3;

	// variables
	VisibleImage ship;
	boolean alive;
	protected Image image;
	double velocity;
	boolean clear;
	protected ArrayList<Shot> shots;
	Pack pack;
	SpaceInvaders si;
	DrawingCanvas c;

	// constructor
	public Spaceship(Image image, Pack pack, SpaceInvaders si, DrawingCanvas canvas) {
	    ship = new VisibleImage(image, canvas.getWidth() / 2.0, canvas.getHeight() - 60, SHIP_WIDTH, SHIP_HEIGHT, canvas);
	    alive = true;
	    this.image = image;
	    velocity = 0;
	    clear = false;
	    shots = new ArrayList<Shot>();
	    this.pack = pack;
	    this.si = si;
	    this.c = canvas;
	    start();
	}
  
	
	// accessors
	public double getH() {
		h = ship.getHeight();
		return h;
	}

	public double getW() {
		w = ship.getWidth();
	    return w;
	}

	public double getX() {
		x = ship.getX();
	    return x;
	}

	public double getY() {
		y = ship.getY();
	    return y;
	}

	// kill
	public void kill(FilledRect b) {
		alive = false;
		b.removeFromCanvas();
	}

	// check alive
	public boolean living() {
		return alive;
	}

	// return image for checking overlap
	public Drawable2DInterface getBody() {
		return ship;
	}
		
	
	// changes velocity to positive or negative
	public void setVelocity(int direction) {
		if (direction == 1)
			velocity = V;
		else if (direction == -1)
			velocity = -1 * V;
		else
			velocity = 0;
	}

	
	// sets target to pack
	public void setTarget(Pack pack) {
		this.pack = pack;
	}
	
	// creates new shot
	public void shoot() {
		shots.add(new Shot(ship.getX() + ship.getWidth() / 2, ship.getY(), -10, pack.getShootables(), Color.WHITE, c));
	}

	// clears ship (used when running game again)
	public void clear() {
		clear = true;
		if (ship.overlaps(SpaceInvaders.background))
			ship.removeFromCanvas();
		for (Shot b : shots) {
			if (b.getBody().overlaps(SpaceInvaders.background))
				b.deleteShot();
		}
	}

	// runs ship
	public void run() {
		while (alive) {
			double x = ship.getX();
			if ((x + velocity) > 0 && (x + velocity + ship.getWidth()) < c.getWidth()) {
				ship.move(velocity, 0);
			}
			if (clear) {
				break;
			}
			pause(15);
		}
		if (!alive) {
			si.loss();
		}
	}
}
