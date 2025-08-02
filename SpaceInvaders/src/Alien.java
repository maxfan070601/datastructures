import java.awt.*;
import objectdraw.*;


// todo 2. Create a class Alien that implements the Shootable interface.
public class Alien implements Shootable {

	private double x;
	private double y;
	private double w;
	private double h;
	private boolean alive;
	Pack pack;
	DrawingCanvas c;
	VisibleImage s;

	public Alien(Image alien, double x, double y, double h, double w, Pack pack, DrawingCanvas canvas) {
		this.x=x;
		this.y=y;
		this.w=w;
		this.h=h;
		s = new VisibleImage(alien, x, y, h, w, canvas);
		this.alive = true;
		this.c = canvas;
		this.pack = pack;
		
	}
	
	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public double getW() {
		return w;
	}

	public double getH() {
		return h;
	}

	public VisibleImage getImage() {
		return s;
	}

	public void move(double dx, double dy) {
        s.move(dx, dy);
    }

	public boolean isAlive() {
		return alive;
	}
	
	public void kill(FilledRect ShotRect) {
		alive = false;
		s.removeFromCanvas();
		
	}
}
