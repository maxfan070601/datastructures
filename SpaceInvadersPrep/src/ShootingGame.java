import objectdraw.*;
import java.awt.*;

public class ShootingGame extends WindowController {
	
	public void begin() {
		Image spaceship = getImage("spaceship.png");
		FilledRect target = new FilledRect(50, 50, 100, 30, canvas);
		Spaceship vi = new Spaceship(spaceship, 200, 200, 100, 120, target, canvas);
		target.setColor(Color.RED);
	}
	
	public static void main(String args[]) {
		ShootingGame g = new ShootingGame();
		g.startController(500, 500);
	}
	
}
