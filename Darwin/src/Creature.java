import java.util.ArrayList;

import structure.Assert;

/**
 * This class represents one creature on the board.
 * Each creature remembers its species, position, direction,
 * and the world in which it is living.
 * <p>
 * In addition, the Creature remembers the next instruction
 * out of its program to execute.
 * <p>
 * The creature is also repsonsible for making itself appear in
 * the WorldMap.  In fact, you should only update the WorldMap from
 * inside the Creature class. 
 */

public class Creature {
	
    /**
     * Create a creature of the given species, with the indicated
     * position and direction.  Note that we also pass in the
     * world-- remember this world, so that you can check what
     * is in front of the creature and to update the board
     * when the creature moves.
	 * @param species The species of the creature
	 * @param world The world in which the creature lives
	 * @param pos The position of the creature
	 * @param dir The direction the creature is facing
	 * @pre species, world, and pos must be non-null
	 * @pre pos must be within the bounds of world
	 * @pre dir must be one of: Position.NORTH, Position.SOUTH, Position.EAST
	 *                          or Positon.WEST
	 * @pre the world map must have been created
	 * @post creates a creature of species species in world world at position
	 *       pos facing direction dir
	 * @post initializes instance variables so that the creature knows what
	 *		 instruction to begin executing
	 * @post displays the creature on the world map
     */
	
	// initializing variables
	private Species species;
	private World<Creature> world;
	private Position pos;
	private int dir;
	private int step = 1;
	
	// constructor for species
    public Creature(Species species, World<Creature> world, Position pos, int dir) {
    	this.species = species;
    	this.world = world;
    	this.pos = pos;
    	this.dir = dir;
    	WorldMap.displaySquare(pos, Character.toUpperCase(species.getName().charAt(0)), dir, species.getColor());
	}

    /**
     * Return the species of the creature.
     */
    public Species species() {
    	return species;
	}

    /**
     * Return the current direction of the creature.
     */
    public int direction() {
    	return dir;
    }

    /**
     * Return the position of the creature.
     */
    public Position position() {
    	return pos;
    }

    /**
     * Execute steps from the Creature's program until 
     * a hop, left, right, or infect instruction is executed.
	 * @post Creature takes one turn's worth of instructions
	 * @post display is updated to reflect movement of this creature
	 *
     */
    public void takeOneTurn() {
    	
    	// flags executeCondition if hop, left, right, or infect is executed
    	boolean executeCondition = true;
    	
    	// runs while program doesn't go out of bounds & doesn't run hop, left, right, infect
    	while (executeCondition && step <= species.programSize()) {
    		Instruction current = species.programStep(step);
    		Species target;
    		Position adjacent = pos.getAdjacent(dir);
    		
    		// switches to opcode
    		switch(current.getOpcode()) {
	    		case 1: // hop
	    			if (world.inRange(adjacent) && world.get(adjacent) == null) {
	    				WorldMap.displaySquare(pos, ' ', dir, species.getColor());
	    				world.set(pos, null);
	    	    		pos = pos.getAdjacent(dir);
	    	    		world.set(pos, this);
	    			}
	    			executeCondition = false;
	    			break;
	    		case 2: // left 
	    			dir = (dir + 3) % 4;
	    			executeCondition = false;
	    			break;
	    		case 3: // right
	    			dir = (dir + 1) % 4;
	    			executeCondition = false;
	    			break;
	    		case 4: // infect
	    			if(world.inRange(adjacent) && world.get(adjacent) != null) {
	    				target = world.get(adjacent).species();
	    	    		if(!target.equals(species)) {
	    	    			world.get(adjacent).species = species;
	    	    			if (current.getAddress() == 0) {
	    	    				world.get(adjacent).step = 1;
	    	    			}
	    	    			else {
	    	    				// step always increments at end of loop so keeps it at the same step
	    	    				world.get(adjacent).step = current.getAddress()-1; 
	    	    			}
	    	    			WorldMap.displaySquare(adjacent, species.getName().charAt(0), world.get(adjacent).direction(), species.getColor());
	    	    		}
	    			}
	    			executeCondition = false;
	    			break;
	    		case 5: // ifempty
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			if(world.inRange(adjacent) && world.get(adjacent) == null) {
	    				step = current.getAddress()-1;
	    			}
	    			break;
	    		case 6: //ifwall
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			if(!world.inRange(adjacent)) {
	    				step = current.getAddress()-1;
	    			}
	    			break;
	    		case 7: //ifsame
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			if(world.inRange(adjacent) && world.get(adjacent) != null) {
	    				target = world.get(adjacent).species();
	    				if(target.equals(species)) {
	    	    			step = current.getAddress()-1;
	    	    		}	
	    			}	
	    			break;
	    		case 8: //ifenemy
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			if(world.inRange(adjacent) && world.get(adjacent) != null) {
	    				target = world.get(adjacent).species();
	    				if(!target.equals(species)) {
	            			step = current.getAddress()-1;
	    				}
	    			}
	    			break;
	    		case 9: //ifrandom
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			if(Math.random()<0.5) step = current.getAddress()-1;
	    			break;
	    		case 10: //go
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			step = current.getAddress()-1; 
	    			break;
	    			
	    		// extension: better eyesight
	    		case 11: //ifenemyleft
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			// checks left of creature
	    			adjacent = pos.getAdjacent((dir+3)%4);
	    			if(world.inRange(adjacent) && world.get(adjacent) != null) {
	    				target = world.get(adjacent).species();
	    				if(!target.equals(species)) {
	            			step = current.getAddress()-1;
	    				}
	    			}
	    			break;
	    		case 12: //ifenemyright
	    			Assert.pre(current.getAddress() <= species.programSize(), "Step out of bounds");
	    			// checks right of creature
	    			adjacent = pos.getAdjacent((dir+1)%4);
	    			if(world.inRange(adjacent) && world.get(adjacent) != null) {
	    				target = world.get(adjacent).species();
	    				if(!target.equals(species)) {
	            			step = current.getAddress()-1;
	    				}
	    			}
	    			break;
    		}
    		step++;
		}
		WorldMap.displaySquare(pos, species.getName().charAt(0), dir, species.getColor()); 
	}
    
    // hop initially to test hop method
	// rover covers all other methods and infects hop passes
    public static void main(String[] args) {
 
    	// creates 5 by 5 world
    	World<Creature> world = new World<Creature>(5, 5);
		WorldMap.createWorldMap(5, 5);
		
		// declares variables for creatures
		Position p = new Position(2, 2);
		Position p2 = new Position(2, 4);
		int dir = 0;
		Species s = new Species("Hop.txt");
		Species s2 = new Species("Rover.txt");

		// creates creatures and puts them on the board
		ArrayList<Creature> creatures = new ArrayList<Creature>();
		Creature c = new Creature(s, world, p, dir);
		Creature c2 = new Creature(s2, world, p2, dir);
		creatures.add(c);
		creatures.add(c2);
		world.set(p, c);
		world.set(p2, c2);
		
		// tests species, direction, position functions to see if they are equal
		if (!c.species().equals(s)) {
			System.out.println("Species not equal");
		}
		else {
			System.out.println("Species equal");
		}
		
		if (c.direction() != 0) {
			System.out.println("Directions not equal");
		}
		else {
			System.out.println("Directions equal");
		}
		
		if (!c.position().equals(p)) {
			System.out.println("Positions not equal");
		}
		else {
			System.out.println("Postions equal");
		}
		
		// runs forever
		while (true) {
			c.takeOneTurn();
			System.out.println("Hop" + ", " + c.position() + ", " + c.direction());
			c2.takeOneTurn();
			System.out.println("Rover" + ", " + c2.position() + ", " + c2.direction());
			WorldMap.pause(100);
		}
    }

}
