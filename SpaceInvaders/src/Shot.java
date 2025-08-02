import java.awt.*;
import java.util.ArrayList;
import objectdraw.*;

public class Shot extends ActiveObject implements Shootable {
    private double x;
    private double y;
    private double w;
    private double h;
    FilledRect shot;
    double velo = 10;
    ArrayList<Shootable> shootables;
    DrawingCanvas c;

    public Shot(double x, double y, double h, double w, DrawingCanvas c, ArrayList<Shootable> shootables) {
        this.c = c;
        shot = new FilledRect(x, y, h, w, c);
        shot.setColor(Color.WHITE);
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.shootables = shootables;
        start(); 
    }

    public void move(double y) {
        shot.move(0, y);
        checkCollisions(); // Check for collisions after each move
        System.out.println(shootables.size());
    }

    public void run() {
        while (shot.getY() > 0) {
            // todo 3 change shot's y position
//            this.move(VELOCITY);
//            this.y += VELOCITY;
            pause(30);
        }
        shot.removeFromCanvas();
        shootables.remove(this); // Remove from the shootables list when the shot goes out of bounds
    }

    private void checkCollisions() {
        for (int i = 0; i < shootables.size(); i++) {
            Shootable currentShootable = shootables.get(i);
//            System.out.println("currentShootable: " + currentShootable);

            if (currentShootable != this && checkCollision(currentShootable)) {
                System.out.println("currentShootable: " + currentShootable);
                handleCollision(currentShootable);
            }
        }
    }


    private boolean checkCollision(Shootable shootable) {
        double x1 = getX();
        double y1 = getY();
        double w1 = getW();
        double h1 = getH();

        double x2 = shootable.getX();
        double y2 = shootable.getY();
        double w2 = shootable.getW();
        double h2 = shootable.getH();

        // todo 4 check if the shot and the shootable overlap

//        System.out.println("x1: " + x1 + " y1: " + y1 + " w1: " + w1 + " h1: " + h1);
//        System.out.println("x2: " + x2 + " y2: " + y2 + " w2: " + w2 + " h2: " + h2);

        boolean xOverlap = (x1 < x2 && x2 < x1 + w1) || (x2 < x1 && x1 < x2 + w2);
        boolean yOverlap = (y1 < y2 && y2 < y1 + h1) || (y2 < y1 && y1 < y2 + h2);
        boolean overlap = xOverlap && yOverlap;
        return xOverlap && yOverlap;

//        return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
    }

    private void handleCollision(Shootable shootable) {
        // Handle the collision as needed
        // For example, remove both objects from the canvas and the shootables list
        System.out.println(shootable.getClass());
        if (shootable instanceof Alien) {
            System.out.println("Alien:     kill");
//            ((Alien) shootable).kill();
        }

        // Remove the shot from the canvas
        shot.removeFromCanvas();

        // Remove from the shootables list
        shootables.remove(shootable);
//        shootables.remove(this);
    }

    private void handleCollision(Alien alien) {
        // Handle the collision as needed
        // For example, remove both objects from the canvas and the shootables list
//        alien.kill();

        // Remove the shot from the canvas
        shot.removeFromCanvas();

        // Remove from the shootables list
        shootables.remove(alien);
        shootables.remove(this);
    }

    @Override
    public double getX() {
        return x;
    }

    @Override
    public double getY() {
        return y;
    }

    @Override
    public double getW() {
        return w;
    }

    @Override
    public double getH() {
        return h;
    }

    public Rectangle getBounds() {
        return new Rectangle((int) getX(), (int) getY(), (int) getW(), (int) getH());
    }

	@Override
	public void kill(FilledRect ShotRect) {
		// TODO Auto-generated method stub
		
	}
}
