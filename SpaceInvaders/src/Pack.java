import java.awt.*;
import java.util.*;
import objectdraw.*;

public class Pack extends ActiveObject{


    private static final int HEIGHT = 80;
    private static final int WIDTH = 80;
    private static final double OFFSET = 0.7;

    private static final int SHIP_WIDTH = 40;
    private static final int SHIP_HEIGHT = 40;

    private ArrayList<ArrayList<Alien>> pack;
    private double velo = 30;
    private ArrayList<Shot> shots;
    private ArrayList<Shootable> selfShootables;
    private boolean running;
    private Random r;
    private Spaceship s;
    private Shootable ss;
    private SpaceInvaders si;
    private DrawingCanvas c;
    private Timer timer;

    public Pack(Image invader1, Image invader2, Image invader3, Image invader4, Image invader5, Image invader6, Spaceship s, Shootable ss, SpaceInvaders si, DrawingCanvas canvas) {
    	
    	// initializing variables
        pack = new ArrayList<ArrayList<Alien>>();
        velo = 30.0;
        shots = new ArrayList<Shot>();
        selfShootables = new ArrayList<Shootable>();
        running = true;
        r = new Random();
        this.s = s;
        this.ss = ss;
        this.si = si;
        timer = new Timer();
        this.c = canvas;
        
        // constructing pack
        for (int i = 0; i < 6; i++) {
            pack.add(new ArrayList<>());
        }
        for (int c = 0; c < 9; c++) {
            pack.get(0).add(new Alien(invader1, c * WIDTH * OFFSET, 0.25 * OFFSET * HEIGHT, SHIP_WIDTH, SHIP_HEIGHT, this, canvas));
        }
        for (int c = 0; c < 9; c++) {
            pack.get(1).add(new Alien(invader2, c * WIDTH * OFFSET, OFFSET * HEIGHT, SHIP_WIDTH, SHIP_HEIGHT, this, canvas));
        }
        for (int c = 0; c < 9; c++) {
            pack.get(2).add(new Alien(invader3, c * WIDTH * OFFSET, 2 * OFFSET * HEIGHT, SHIP_WIDTH, SHIP_HEIGHT, this, canvas));
        }
        for (int c = 0; c < 9; c++) {
            pack.get(3).add(new Alien(invader4, c * WIDTH * OFFSET, 3 * OFFSET * HEIGHT, SHIP_WIDTH, SHIP_HEIGHT, this, canvas));
        }
        for (int c = 0; c < 9; c++) {
            pack.get(4).add(new Alien(invader5, c * WIDTH * OFFSET, 4 * OFFSET * HEIGHT, SHIP_WIDTH, SHIP_HEIGHT, this, canvas));
        }
        for (int c = 0; c < 9; c++) {
            pack.get(5).add(new Alien(invader6, c * WIDTH * OFFSET, 5 * OFFSET * HEIGHT, SHIP_WIDTH, SHIP_HEIGHT, this, canvas));
        }
        start();
    }


    private void moveInvaders(double pause) {
        // Move right ten times
    	pause(1000-pause*100);
        for (int i = 0; i < 10; i++) {
            movePackHorizontally(velo);
            pause(1000-pause*100); // Adjust the pause duration as needed
        }

        // Move down once
        movePackVertically(HEIGHT);

    	pause(1000-pause*120);

        // Move left ten times
        for (int i = 0; i < 10; i++) {

            movePackHorizontally(-velo);
            pause(1000-pause*120); // Adjust the pause duration as needed
        }

        // Move down once
        movePackVertically(HEIGHT);
    }

    public void movePackHorizontally(double dx) {
        for (ArrayList<Alien> row : pack) {
            for (Alien alien : row) {
                alien.move(dx, 0);
            }
        }
    }

    private void movePackVertically(double dy) {
        for (ArrayList<Alien> row : pack) {
            for (Alien alien : row) {
                alien.move(0, dy);
            }
        }
    }
    
    
    private boolean checkCollision(FilledRect r) {
        for (ArrayList<Alien> row : pack) {
            for (Alien alien : row) {
                double alienX = alien.getX();
                double alienY = alien.getY();
                double alienWidth = alien.getW();
                double alienHeight = alien.getH();

                double rectX = r.getX();
                double rectY = r.getY();
                double rectWidth = r.getWidth();
                double rectHeight = r.getHeight();

                if (alienX < rectX + rectWidth &&
                    alienX + alienWidth > rectX &&
                    alienY < rectY + rectHeight &&
                    alienY + alienHeight > rectY) {
                    return true; // Collision detected
                }
            }
        }
        return false; // No collision
    }
    
    public ArrayList<Shootable> getShootables() {
    	 ArrayList<Shootable> s = selfShootables;
    	 for (int i = 0; i < pack.size(); i++) {
    		 for (int j = 0; j < pack.size(); j++) {
    			 s.add(pack.get(i).get(j));
    		 }
    	 }
    	return s;
    }
    
    public void shoot() {
    	while (running) {
    		
    	}
    }
    
    public void run() {
    	for (double i = 1; i < 10; i *= 1.8) {
        	moveInvaders(i);
    	}
    }


    /*public void incoming(FilledRect rect) {
        for (int r = 0; r < pack.size(); r++) {
            for (int c = 0; c < pack.get(r).size(); c++) {
                if (checkCollision(rect)) {
                    pack.get(r).get(c).kill();
                }
            }
        }
    }
	*/




}
