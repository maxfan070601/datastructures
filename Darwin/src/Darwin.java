import java.util.ArrayList;
/**
* This class controls the simulation. The design is entirely up to
* you. You should include a main method that takes the array of
* species file names passed in and populates a world with species of 
* each type.
* <p>
* Be sure to call WorldMap.pause every time
* through the main simulation loop or else the simulation will be too fast
* and keyboard / mouse input will be slow. For example: 
* <pre>
*	public void simulate() {
*	for (int rounds = 0; rounds < numRounds; rounds++) {
*           giveEachCreatureOneTurn();
*           WorldMap.pause(100);
*         }
*	}
* </pre>
*/
/* Thought Questions 
 * 1. To write a program that determines what species wins more often,
 * I would make an automated simulator that runs a program similar to
 * Darwin multiple times. For instance, I could put the main method in
 * Darwin in a for loop for (int i=0; i<1000; i++) {}. This loop would
 * run Darwin 1000 times. However, the current version of Darwin doesn't
 * terminate even when there is only one species in the world left. To fix
 * this, we would change the while True condition in the second while loop 
 * of the main method in Darwin to while (allRover == false && while
 * allFlytrap == false). These booleans would be modified before the
 * second while loop by looping through the creatures arrayList and checking 
 * each creature. Then, when the program terminates, if allRover was true,
 * Rover won, and a variable roverWinSum which counts the amount of wins and 
 * must be declared outside of the for loop that runs Darwin 1000 times,
 * is incremented by one. The same is true for allFlytrap and flytrapWinSum.
 * To calculate the win percentage, we just take each of these numbers and divide
 * by the total amount of trials to get the win percenage of each.
 * 
 * 2. A just-in-time (JIT) compiler has elements of both a compiler and an interpreter.
 * It reads a high-level language, then is transferred into bytecode, which an interpretive
 * language understands, and then loaded into the memory. However, unlike a traditional 
 * compiler that transfers the entire program into machine code that it executes,
 * a JIT compiler will do sections at a time during runtime, which is then directly
 * executed by the CPU. Thus, a JIT compiler has advantages both in terms of startup time 
 * and provides a balance between bytecode that interpreters understand and machine code
 * that make compilers fast. In addition, it has the added advantage that it will flag errors
 * while maintaining its speed.
 * 
 * 3. In my experience using the go statement, I think it works incredibly well and concisely
 * for smaller programs, such as Flytrap. It makes the program very simple to write 
 * and can make the program repeat very easily in just one line. However, in Rover,
 * which is more complicated, go gets very confusing very quickly, as there are four go statements.
 * In addition, having loops in parentheses rather than citing the line number is much simpler—
 * rather than writing the line number for the go, you can just have the loop start and end at specific
 * points. I do think that go is a very beautiful way to execute programs, but ultimately it gets
 * too convoluted and does truly make "too much an invitation to make a mess of one’s program".
 */


public class Darwin {
	

	/**
	* The array passed into main will include the arguments that 
	* appeared on the command line. For example, running "java 
	* Darwin Hop.txt Rover.txt" will call the main method with s 
	* being an array of two strings: "Hop.txt" and "Rover.txt". 
	*/
	public static void main(String args[]) {
		
		// initializes arrayList of creatures and 15 by 15 world
		ArrayList<Creature> creatures = new ArrayList<Creature>();
		World<Creature> worldGrid = new World<Creature>(15, 15);
		WorldMap.createWorldMap(15, 15);
		
		// loops through every species in run configurations and initializes each species to the inputs in args
		for(int i=0; i < args.length; i++) {
			Species species = new Species(args[i]);
			// population counter ensures 10 creatures per species
			int pop = 0;
			while (pop < 10) {
				// generates random spawning direction and position for each creature
				int dir = (int) (Math.random()*4);
				Position pos = new Position((int) (Math.random()*14), (int) (Math.random()*14));
				// creates creatures in non-populated places
				if(worldGrid.get(pos) == null) {
					Creature c = new Creature(species, worldGrid, pos, dir);
					pop++;
					worldGrid.set(pos, c);
					creatures.add(c);
				}
				
				// can comment this out if player doesn't want to watch world being populated
				WorldMap.pause(20);
			}
		}
		
		// darwin animation runs forever
		while (true) {
			// each creature takes a turn
	    	for (int i=0; i<creatures.size(); i++) {
	    		creatures.get(i).takeOneTurn();
	    	}
	    	WorldMap.pause(69);
		}
	}
}
