import objectdraw.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class SpaceInvaders extends WindowController implements KeyListener {


	private static final long serialVersionUID = 1L;
	// Constants for the window
	private static final int HEIGHT = 800;
	private static final int WIDTH = 800;
	
	private static FilledRect bg;
	private boolean flag;
	private Text text;
	private Spaceship ship;
	private Alien alien;
	private Pack pack;

	// remember whether a key is currently depressed
	private boolean keyDown;

	public void begin() {

		/* This code will make it so the window cannot be resized */

		Container c = this;
		while(! (c instanceof Frame)) {
			c = c.getParent();
		}
		((Frame)c).setResizable(false);

		flag = false;
		FilledRect background = new FilledRect(0, 0, WIDTH, HEIGHT, canvas);
		background.setColor(Color.BLACK);
		background.sendToFront();
		background.hide();

		Image invader1 = getImage("invader1.png");
		Image invader2 = getImage("invader2.png");
		Image invader3 = getImage("invader3.png");
		Image invader4 = getImage("invader4.png");
		Image invader5 = getImage("invader5.png");
		Image invader6 = getImage("invader6.png");
//		pack = new Pack(invader1, invader2, invader3, invader4, invader5, invader6, canvas);
//		
		text = new Text("Click to Start the Game.", canvas.getWidth()/2, canvas.getHeight()/2, canvas);
		text.moveTo(text.getX()-text.getWidth()/2, text.getY());
		text.setFontSize(24);
		
		// todo 1

		requestFocus();
		addKeyListener(this);
		canvas.addKeyListener(this);
	}

	public void onMouseClick(Location l) {
		if (flag == false) {
			flag = true;
			text.hide();
//			background.show();
			
            Image shipImage = getImage("ship.png");
//            ship = new Spaceship(shipImage, WIDTH / 2, 6 * HEIGHT / 7, 50, 50, canvas, shootables);
            flag = true;

            // Add the spaceship to the shootables list
//            shootables.add(ship);
        }

	}


	// Handle the arrow keys by telling the ship to go in the direction of the arrow.
	public void keyTyped(KeyEvent e)
	{
		if(flag==true) {
			if ( e.getKeyCode() == KeyEvent.VK_SPACE ||
				 e.getKeyCode() == KeyEvent.VK_UP ) {
					ship.shoot();			// insert code to handle press of up arrow or space bar
			}
			else if (e.getKeyCode() == KeyEvent.VK_LEFT ) {
				ship.setVelocity(-1);
			}
			else if ( e.getKeyCode() == KeyEvent.VK_RIGHT ) {
				ship.setVelocity(1);
			// insert code to handle press of right arrow
			}
		}
	}

	// Remember that the key is no longer down.
	public void keyReleased(KeyEvent e)
	{
		keyDown = false;
		if (e.getKeyCode() == KeyEvent.VK_LEFT ||
                    e.getKeyCode() == KeyEvent.VK_RIGHT ) {
					ship.setVelocity(0);
		    // insert code to handle key release (optional stopping of base)
		}
	}

	// Handle the pressing of the key the same as typing.
	public void keyPressed(KeyEvent e)
	{
		if (!keyDown)
		{
			keyTyped(e);
		}

		keyDown = true;
	}

    public static void main(String[] args) {
        new SpaceInvaders().startController(WIDTH, HEIGHT);
	}
}
