import objectdraw.*;
import java.awt.Image;
import java.util.*;

public class Pack extends ActiveObject {

  // dimensions of pack
    private static final int ALIEN_ROW = 9;
    private static final int ALIEN_HEIGHT = 30;
    private static final int ALIEN_WIDTH = 30;
    private static final int ALIEN_GAP = 20;
    private double velo = 30;


    // variables used in class
    private Alien[] pack;
    private boolean running;
    private Image[] pics;
    private int aliveCount;
    private Random random;
    private Shootable ship;
    private ArrayList<Shootable> bullets;
    private ArrayList<Shot> shots;
    private SpaceInvaders si;


    // constructor
    public Pack(Image invader1, Image invader2, Image invader3, Image invader4, Image invader5, Image invader6, Shootable ship, SpaceInvaders si, DrawingCanvas canvas) {

    // creates a 54-alien size pack and array of 6 images for the 6 aliens
    pack = new Alien[54];
    pics = new Image[6];

    // sets the image array to the aliens
    pics[0] = invader1;
    pics[1] = invader2;
    pics[2] = invader3;
    pics[3] = invader4;
    pics[4] = invader5;
    pics[5] = invader6;

    // initializes variables
    bullets = new ArrayList<Shootable>();
    this.ship = ship;
    random = new Random();
    running = true;
    this.si = si;
    shots = new ArrayList<Shot>();

    // sets each slot in the pack to the corresponding alien and image
    for (int j = 0; j < ALIEN_ROW; j++) {
      pack[j] = new Alien(pics[0], (1 + j) * ALIEN_GAP + j * ALIEN_WIDTH,
          (1 + 0) * ALIEN_GAP + 0 * ALIEN_WIDTH, ALIEN_WIDTH, ALIEN_HEIGHT, this, canvas);
    }

    for (int j = 0; j < ALIEN_ROW; j++) {
      pack[j + ALIEN_ROW] = new Alien(pics[1], (1 + j) * ALIEN_GAP + j * ALIEN_WIDTH,
          (1 + 1) * ALIEN_GAP + 1 * ALIEN_WIDTH, ALIEN_WIDTH, ALIEN_HEIGHT, this, canvas);
    }

    for (int j = 0; j < ALIEN_ROW; j++) {
      pack[j + 2 * ALIEN_ROW] = new Alien(pics[2], (1 + j) * ALIEN_GAP + j * ALIEN_WIDTH,
          (1 + 2) * ALIEN_GAP + 2 * ALIEN_WIDTH, ALIEN_WIDTH, ALIEN_HEIGHT, this, canvas);
    }

    for (int j = 0; j < ALIEN_ROW; j++) {
      pack[j + 3 * ALIEN_ROW] = new Alien(pics[3], (1 + j) * ALIEN_GAP + j * ALIEN_WIDTH,
          (1 + 3) * ALIEN_GAP + 3 * ALIEN_WIDTH, ALIEN_WIDTH, ALIEN_HEIGHT, this, canvas);
    }

    for (int j = 0; j < ALIEN_ROW; j++) {
      pack[j + 4 * ALIEN_ROW] = new Alien(pics[4], (1 + j) * ALIEN_GAP + j * ALIEN_WIDTH,
          (1 + 4) * ALIEN_GAP + 4 * ALIEN_WIDTH, ALIEN_WIDTH, ALIEN_HEIGHT, this, canvas);
    }

    for (int j = 0; j < ALIEN_ROW; j++) {
      pack[j + 5 * ALIEN_ROW] = new Alien(pics[5], (1 + j) * ALIEN_GAP + j * ALIEN_WIDTH,
          (1 + 5) * ALIEN_GAP + 5 * ALIEN_WIDTH, ALIEN_WIDTH, ALIEN_HEIGHT, this, canvas);
    }
    aliveCount = pack.length;
    start();
  }

  // clears pack
    public void clear() {
    running = false;
    for (int i=0; i<pack.length; i++) {
      pack[i].getBody().removeFromCanvas();
    }
    for (int i=0; i<shots.size(); i++) {
      if (shots.get(i).getBody().overlaps(SpaceInvaders.background))
          shots.get(i).deleteShot();
    }
    }

  // returns points
  public String getPoints() {
      int points = (54 - aliveCount) * 10;
      return points + "/540.";
  }

  public Shootable[] getShootables() {
    Shootable[] targets = new Shootable[bullets.size() + pack.length];

    // Copy bullets to targets
    for (int i = 0; i < bullets.size(); i++) {
      targets[i] = bullets.get(i);
    }

      // Copy aliens to targets
      System.arraycopy(pack, 0, targets, bullets.size(), pack.length);

      return targets;
  }

  // decreases alive count by 1
  public void killed(int index) {
    aliveCount--;
  }

  public void shoot() {
    // tracks if shot has been shot
    boolean shot = false;

    // stores shootable aliens
    ArrayList<Integer> shootable = new ArrayList<Integer>();

    // flags new column for the aliens
    boolean col = false;
    if (aliveCount > 0) {
    // keeps shooting until shot has been shot
      while (!shot) {
        // iterates through aliens and checks which ones are shootable
        for (int i = 0; i < ALIEN_ROW; i++) {
          col = true;
          for (int j = 0; j < pics.length; j++) {
            if (pack[i * pics.length + j].living()) {
              shootable.add(i * pics.length + j);
              if (!col && shootable.size() != 1) {
                shootable.remove(shootable.size() - 2);
              }
            }
            col = false;
          }
        }
        // selects random alien from shootable and alive list
        int i = random.nextInt(shootable.size());

        // shoots and adds it to lists to track shootables
        shot = true;
        bullets.add(pack[shootable.get(i)].shoot(ship));
        shots.add(pack[shootable.get(i)].shoot(ship));
      }
    }
  }

  public int getAlive() {
    return aliveCount;
  }
  
  // checks if alien reaches the bottom of the screen
  public double getHighestY() {
    double highestY = 0;
    for (int i=0; i<pack.length; i++) {
      if (pack[i].living()) {
        double y = pack[i].getY();
        if (y > highestY) {
          highestY = y;
        }
      } 
    }
    return highestY;
}
  // makes pack move and shoot
  private void packMoveShoot(double pause) {
      // move right ten times
    pause(1000-pause*100);
        for (int i = 0; i < 10; i++) {
          moveVertical(velo);
          shoot();
          pause(1000-pause*100); 
        }

      // move down once
        moveHorizontal(ALIEN_HEIGHT);
        pause(1000-pause*120);

      // move left ten times
        for (int i = 0; i < 10; i++) {
          moveVertical(-velo);
          shoot();
          pause(1000-pause*100); 
        }

      // move down once
          moveHorizontal(velo);
  }

  // move pack horizontally
  public void moveVertical(double dx) {
    for (int i = 0; i<pack.length; i++) {
      pack[i].move(dx, 0);      
    }
  }

  // move pack horizontally
  private void moveHorizontal(double dy) {
    for (int i = 0; i<pack.length; i++) {
          pack[i].move(0, dy);
    }
  }

  // runs all functions for pack
  public void run() {
    while (running) {
      for (double i = 1; i < 10; i *= 1.8) {
        packMoveShoot(i);
      }
      bullets.removeIf(bullet -> !(bullet.living()));
      if (aliveCount == 0) {
        si.win();
      } else if (getHighestY() > ship.getBody().getY()) {
        si.loss();
      }
    }	
  }
}
