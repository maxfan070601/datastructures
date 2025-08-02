import objectdraw.*;
import java.awt.*;

public class Alien implements Shootable {
	VisibleImage alien;
	private boolean living;
	Pack pack;
	int index;
	private double x;
	private double y;
	private double w;
	private double h;
	DrawingCanvas c;

	// constructor
	public Alien(Image image, double x, double y, double w, double h, Pack pack, DrawingCanvas canvas) {
		alien = new VisibleImage(image, x, y, w, h, canvas);
		living = true;
		this.x = x;
		this.y = y;
    	this.w = w;
    	this.h = h;
    	this.pack = pack;
    	this.c = canvas;
	}
	
	// accessor methods
  	public double getH() {
  		h = alien.getHeight();
  		return h;
	}

	public double getW() {
		w = alien.getWidth();
	    return w;
	}

	public double getX() {
		x = alien.getX();
	    return x;
	}

	public double getY() {
		y = alien.getY();
	    return y;
	}

	// move
	public void move(double dx, double dy) {
		alien.move(dx, dy);
	}
	
	// shoot
	public Shot shoot(Shootable t) {
		if (living) {
			return new Shot(getX() + getW() / 2, getY() + getH(), 6, t, Color.YELLOW, c);
		}
		else {
			return new Shot(getX() + getW() / 2, getY() + getH(), 0, t, Color.BLACK, c);
		}
	}
	
	// gets image 
	public Drawable2DInterface getBody() {
		return alien;
	}

	// checks if alive
	public boolean living() {
		return living;
	}

	// kill
	public void kill(FilledRect b) {
		living = false;
		alien.hide();
		pack.killed(index);
	}
}