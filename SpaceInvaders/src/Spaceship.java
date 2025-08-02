import java.awt.*;
import java.util.ArrayList;

import objectdraw.*;

public class Spaceship extends ActiveObject implements Shootable {
	// Constants for the space ship. 
	// Move into a dedicated class?
	private static final int SHIP_WIDTH = 50;
	private static final int SHIP_HEIGHT = 50;
	private static final double velocity = 0.25;
	private DrawingCanvas canvas;
	private int velo;
	private Shot shot;
	VisibleImage s;
	private ArrayList<Shootable> shootables;
	private int x, y, w, h;
	
	public void run() {
		while (true) {
			if((velo == -1 && s.getX()>1)||(velo == 1 && s.getX()<800-SHIP_WIDTH))
				this.move(velocity*velo);
			pause(1);
		}
	}
	

	public Spaceship(Image ship, int x, int y, int h, int w, DrawingCanvas canvas, ArrayList<Shootable> shootables) {
		this.canvas = canvas;
		s = new VisibleImage(ship, x, y, h, w, canvas);
		velo = 0;
		this.shootables = shootables;
		start();
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
	}

	public void move(double v) {
		s.move(v, 0);
	}
	public void setVelocity(int v) {
		velo = v;
	}
	
	public void shoot() {
		shot = new Shot(s.getX()+s.getWidth()/2-3, s.getY()+s.getHeight()/2, 5, 10, canvas, shootables);
	}


	@Override
	public double getX() {
		// TODO Auto-generated method stub
		return x;
	}


	@Override
	public double getY() {
		// TODO Auto-generated method stub
		return y;
	}


	@Override
	public double getW() {
		// TODO Auto-generated method stub
		return w;
	}


	@Override
	public double getH() {
		// TODO Auto-generated method stub
		return h;
	}


	@Override
	public void kill(FilledRect ShotRect) {
		// TODO Auto-generated method stub
		
	}

}
