import objectdraw.*;

public class Man {
	protected FramedOval head;
	protected DrawableInterface[] bodyParts;
	
	protected static final int MAX_INCORRECT = 6;
	protected static final int HEAD_SIZE = 50;
	protected static final int BODY_SIZE = 50;
	protected static final int ARM_LENGTH = 50;
	protected VisibleImage imageHead;
	protected VisibleImage imageBody;
	protected VisibleImage imageLArm;
	protected VisibleImage imageRArm;
	protected VisibleImage imageLLeg;
	protected VisibleImage imageRLeg;
	protected int numIncorrect;

	public Man(double xPos, double yPos, DrawingCanvas canvas, java.awt.Image ghead, java.awt.Image gbody, java.awt.Image gal, java.awt.Image gar, java.awt.Image gll, java.awt.Image glr) {
		/* TODO: Initialize all of the man's body parts.
		 * Then, use the clear method to hide them all. 
		 * The given (xPos, yPos) specifies the coordinates
		 * for the top of the man's head.
		 */
		
		// initializing head
//		Location head_origin = new Location(xPos-HEAD_SIZE/2, yPos);
//		FramedOval head = new FramedOval(head_origin, HEAD_SIZE, HEAD_SIZE, canvas);
//		bodyParts = new DrawableInterface[MAX_INCORRECT];
//		bodyParts[0] = head;
//		
//		// initializing body
//		bodyParts[1] = new Line(xPos, yPos+HEAD_SIZE, xPos, yPos+HEAD_SIZE+BODY_SIZE, canvas);
//		
//		// initializing arms
//		bodyParts[2] = new Line(xPos, yPos+HEAD_SIZE+BODY_SIZE/4, xPos-ARM_LENGTH, yPos+HEAD_SIZE, canvas);
//		bodyParts[3] = new Line(xPos, yPos+HEAD_SIZE+BODY_SIZE/4, xPos+ARM_LENGTH, yPos+HEAD_SIZE, canvas);
//		
//		// initializing legs
//		bodyParts[4] = new Line(xPos, yPos+HEAD_SIZE+BODY_SIZE, xPos-ARM_LENGTH, yPos+HEAD_SIZE+3*BODY_SIZE/2, canvas);
//		bodyParts[5] = new Line(xPos, yPos+HEAD_SIZE+BODY_SIZE, xPos+ARM_LENGTH, yPos+HEAD_SIZE+3*BODY_SIZE/2, canvas);
		
		// extension: hanging a gargoyle
		imageHead = new VisibleImage(ghead, xPos-HEAD_SIZE, yPos, canvas);
		imageBody = new VisibleImage(gbody, 0.825*xPos, 1.7*(yPos+HEAD_SIZE), 0.825*xPos, yPos+HEAD_SIZE+BODY_SIZE, canvas);
		imageLArm = new VisibleImage(gal, 0.5*xPos, yPos+HEAD_SIZE+BODY_SIZE/4, 0.5*xPos-ARM_LENGTH, yPos+HEAD_SIZE, canvas);
		imageRArm = new VisibleImage(gar, 1.5*xPos, yPos+HEAD_SIZE+BODY_SIZE/4, 0.25*xPos+ARM_LENGTH, yPos+HEAD_SIZE, canvas);
		imageLLeg = new VisibleImage(gll, 0.5*xPos, 1.5*yPos+HEAD_SIZE+BODY_SIZE, 0.5*xPos-ARM_LENGTH, 1.5*yPos+HEAD_SIZE+3*BODY_SIZE/2, canvas);
		imageRLeg = new VisibleImage(glr, 1.5*xPos, 1.5*yPos+HEAD_SIZE+BODY_SIZE, 0.25*xPos+ARM_LENGTH, 1.5*yPos+HEAD_SIZE+3*BODY_SIZE/2, canvas);
				
	}
	
	public void clear() {
		/* TODO: Hide all of the man's body parts */ 
		
		// hides body parts
		imageHead.hide();
		imageBody.hide();
		imageLArm.hide();
		imageRArm.hide();
		imageLLeg.hide();
		imageRLeg.hide();
	}
	
	public void hang() {
		/* TODO: Hang the man */
		
		// for each number incorrect, shows a different body part in order
		numIncorrect ++;
		if (numIncorrect == 1) {
			imageHead.show();
		}
		else if (numIncorrect == 2) {
			imageBody.show();
		}
		else if (numIncorrect == 3) {
			imageLArm.show();
		}
		else if (numIncorrect == 4) {
			imageRArm.show();
		}
		else if (numIncorrect == 5) {
			imageLLeg.show();
		}
		else if (numIncorrect == 6) {
			imageRLeg.show();
		}
	}
	
	public boolean isAlive() {
		/* TODO: Return true if the man is not fully
		 * hanged.  Otherwise, return false. 
		 */
		
		// returns true if numIncorrect < MAX_INCORRECT, otherwise false
		return numIncorrect < MAX_INCORRECT;
	}
	
}
