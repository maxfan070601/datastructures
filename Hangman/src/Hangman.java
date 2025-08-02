// Thought Questions
// 1. onMouseEnter is invoked when the mouse enters the WindowController canvas.
// A program that makes sense to use this is a game where the user collects coins by moving their 
// mouse around, while their mouse is like a magnet and picks up the coins. 
// onMouseExit is invoked when the mouse exits the WindowController canvas. A program that makes
// sense to is when the mouse leaves the screen and goes to another app, the app can automatically
// pause itself, like in any real-time game like a singleplayer shooter. 
// onMouseMove is invoked when the mouse moves. A program that may use this is dimming your screen
// after a while normally, then checking onMouseMove, and if the mouse is moving, then the screen's
// brightness will increase again.
//
// 2. The Rect class is the parent class of FramedRect, and is also the parent of FilledRect.
// FramedRect inherits properties from Rect. Rect is not only a parent class, but also a subclass
// to Rectangular. Its purpose is to group together subclasses and allows FilledRect and FramedRect
// to access its methods, while also allowing them to add methods that only apply to its subclasses.
//
// 3. removeFromCanvas permanently removes the object from the canvas, whereas hide is temporary.
// You should use removeFromCanvas when you no longer need the object for the rest of the program,
// such as in the Hangman project where you get rid of the "click to finish" button, whereas you use
// hide when you are going to show the object later, such as the gallows or man class. In more general terms,
// you should use removeFromCanvas only when you are absolutely sure the object is not needed back for the rest of the
// program, but you should use hide when you are going to show the object again.

import java.awt.Color;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Arrays;
import java.util.ArrayList;

import objectdraw.*;
public class Hangman extends WindowController implements KeyListener {
	
	protected String word = "";
	protected String incorrectLetters = "";
	protected char[] letters;
	protected char[] puzzleLetters;
	protected boolean setup;
	protected int lettersRemaining;
	protected int playerNum = 0;
	
	// extension: makes visible image
	protected java.awt.Image ghead;
	protected java.awt.Image gbody;
	protected java.awt.Image gal;
	protected java.awt.Image gar;
	protected java.awt.Image gll;
	protected java.awt.Image glr;
	
	// GUI Elements
	protected Text label;
	protected Text buttonText;
	
	// extension: displays wrong letters
	protected Text wrongLetterText;
	
	protected FramedRect button;
	protected Text puzzle;
	protected Gallows gallows;
	
	protected static final int WINDOW_SIZE = 900;
	protected static final int TEXT_OFFSET = 10;
	protected static final int PUZZLE_OFFSET = 120;
	protected static final int BUTTON_WIDTH = 200;
	protected static final int BUTTON_HEIGHT = 40;
	

	
    public void begin()
    {
            // Get ready to handle key focuses
            requestFocus();
            addKeyListener(this);
            canvas.addKeyListener(this);
            
            // Set up the GUI for Player to enter the target word.
            label = new Text("Player " + getPlayerNum() + ", please enter a word.", TEXT_OFFSET, TEXT_OFFSET, canvas);
            label.setFontSize(20);
            
            setup = true;
            
            button = new FramedRect(
            		WINDOW_SIZE/2 - BUTTON_WIDTH/2,
            		WINDOW_SIZE/2 - BUTTON_HEIGHT,
            		BUTTON_WIDTH,
            		BUTTON_HEIGHT,
            		canvas);
            button.setColor(Color.RED);
            button.hide();
            
            buttonText = new Text("Click when finished.", 
            		button.getX() + BUTTON_WIDTH/2, 
            		button.getY() + BUTTON_HEIGHT/2, 
            		canvas);
            buttonText.move(buttonText.getWidth()/-2.0, buttonText.getHeight()/-2.0);
            buttonText.hide();
            
            puzzle = new Text("Puzzle to Solve: ", WINDOW_SIZE/2, WINDOW_SIZE - PUZZLE_OFFSET, canvas);
            puzzle.setFontSize(30);
    		puzzle.moveTo(WINDOW_SIZE/2-puzzle.getWidth()/2, puzzle.getY());
    		
    		// displaying wrong letter extension: initializes and hides wrong letter text
    		wrongLetterText = new Text("Incorrect Letters: " + incorrectLetters, WINDOW_SIZE-TEXT_OFFSET*25, TEXT_OFFSET*10, canvas);
    		wrongLetterText.setFontSize(16);
    		wrongLetterText.hide();
    		
    		// mini extension: makes wrong letter text red
    		wrongLetterText.setColor(Color.red);

    }
 
    
    // Required by KeyListener Interface.
    public void keyPressed(KeyEvent e) {}
    public void keyReleased(KeyEvent e) {}
    
    public void keyTyped(KeyEvent e)
    {
    	if(setup) {
    		wrongLetterText.hide();
    		if(word.isEmpty()) puzzle.setText("Puzzle to Solve: ");
    		char letter = Character.toUpperCase(e.getKeyChar());
    		String blank_letters = "";
    		if (Character.isLetter(letter)) {
	    		/* TODO: Update the puzzle text with the letter
	    		 * that was just entered.
	    		 */
    			
    			// make uppercase to match letter input  
    			word = word.toUpperCase() + letter;
    			
    			// word put into array of chars
    			puzzleLetters = word.toCharArray();
    			
    			// letters is array of underscores, filling array
    			letters = new char[word.length()];
    			for (int i=0; i<word.length(); i++) {
    				blank_letters += "_ ";
    				letters[i] = '_';
    			}
    			
    			puzzle.setText("Puzzle to Solve: " + blank_letters);
    			
	    		puzzle.moveTo(WINDOW_SIZE/2-puzzle.getWidth()/2, puzzle.getY());
	    		if(word.length() == 1) {
	    			button.show();
	    			buttonText.show();
	    		}
    		} else if (e.getExtendedKeyCode() == KeyEvent.VK_BACK_SPACE && ! word.isEmpty()) {
    			/* TODO: Add logic to process the delete key having 
    			 * been pressed, adjusting the position of the puzzle
    			 * text accordingly.  Hide the "Click when finished" button 
    			 * if the word has been deleted entirely. 
    			 */
    			String word_deleted = "";
    			blank_letters = "";
    			for (int i=0; i<word.length()-1; i++) {
    				word_deleted += letters[i];
    				blank_letters += "_ ";
    			}
    			word = word_deleted;
    			letters = new char[word.length()];
    			puzzle.setText("Puzzle to Solve: " + blank_letters);
    			puzzle.moveTo(WINDOW_SIZE/2-puzzle.getWidth()/2, puzzle.getY());
    			if (word.length() == 0) {
    				button.hide();
    				buttonText.hide();
    			}
    		}
    	} else if (gallows.isAlive()) { 
    		char guessedLetter = Character.toUpperCase(e.getKeyChar());
    		/* TODO: Add logic to check if the letter
    		 * is in the word. Update the guess word
    		 * if the letter is found, otherwise hang
    		 * the man.
    		 */
    		
    		// starts with no letter found
    		boolean letterFound = false;
    		
    		
    		// loops through
			for (int i = 0; i < puzzleLetters.length; i++) {
    			if (puzzleLetters[i] == guessedLetter) {
    				// updates guess word if guess is correct
    				updateGuessWord(guessedLetter);
    				letterFound = true;
    				break;
    			} 
    		}
			
			// display underscores
			String displayText = "";
			for (int i=0; i<letters.length; i++) {
				displayText += letters[i];
				displayText += ' ';
			}
			
			puzzle.setText("Puzzle to Solve: " + displayText);
		
    		
			// checks if letter not found, then hangs the next portion of man and display it and adds incorrect letter
			if (!letterFound) {
				gallows.hang();
				
				// display wrong letter extension: sets text to incorrect letters
				incorrectLetters += guessedLetter;
				incorrectLetters += ' ';
				wrongLetterText.setText("Incorrect Letters: " + incorrectLetters);
				wrongLetterText.show();
			}
			
			
			
			// this can be checked here because if gallows.hang above, man is not alive and thus game is over
			if (!gallows.isAlive()) {
				wrongLetterText.hide();
				puzzle.setText("The word was: " + word);
				label.setText("Game Over! Player 1 wins.");
			}
    		
    	}
    }
    
    public void onMousePress(Location point) {
    	if (button.contains(point) && !button.isHidden() && ! word.isEmpty()) {
    		/* TODO:  Add logic to exit setup mode and
    		 * start gameplay
    		 */
    		
    		// initializes the gargoyles
    		ghead = getImage("ghead.png");
    		gbody = getImage("gbody.png");
    		gal = getImage("gal.png");
    		gar = getImage("gar.png");
    		gll = getImage("gll.png");
    		glr = getImage("glr.png");
    		
    		// resets the game
    		setup = false;
    		button.hide();
    		buttonText.hide();
    		wrongLetterText.hide();
    		gallows = new Gallows(150, 400, canvas, ghead, gbody, gal, gar, gll, glr);
    		gallows.man.clear();
    	}
    }
    
    public int getPlayerNum() {
    	return playerNum + 1;
    }
	
  
    
    public void updateGuessWord(char guessedLetter) {
    	/* TODO:  Add logic to update the guessed word.
    	 * Also include logic to test if the puzzle has
    	 * been solved (allowing the user to enter a new
    	 * word for their opponent if the puzzle is complete). 
    	 */	
    
    	int spacesRemaining = 0;
    	
    	// loops through
    	for (int i=0; i<letters.length; i++) {
    	// if letter found, displays the letter
    		if (puzzleLetters[i]==guessedLetter) {
    			letters[i] = guessedLetter;
    		}
    		// count how many spaces are remaining
    		if(letters[i]== '_') {
    			spacesRemaining++;
    	}				
    	}
    	if(spacesRemaining==0) {
    		// win if no underscores left
    		word = "";
	    	setup = true;
	    	gallows.clear();
	    	label.hide();
	    	wrongLetterText.hide();
	    	label = new Text("Congratulations! You solved the puzzle. Please enter a word.", TEXT_OFFSET, TEXT_OFFSET, canvas);
	    	label.setFontSize(20);
    	
    	}
    }
    
    public static void main(String[] args) { 
        new Hangman().startController(WINDOW_SIZE, WINDOW_SIZE); 
	}
	
}
