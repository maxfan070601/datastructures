import java.util.*;

import structure.Assert;

import java.io.*;

/**
 * The individual creatures in the world are all representatives of some
 * species class and share certain common characteristics, such as the species
 * name and the program they execute. Rather than copy this information into
 * each creature, this data is recorded once as part of the description for
 * a species and then each creature can simply include the appropriate species
 * pointer as part of its internal data structure.
 * <p>
 * 
 * To encapsulate all of the operations operating on a species within this
 * abstraction, this provides a constructor that will read a file containing
 * the name of the creature and its program, as described in the earlier part
 * of this assignment. To make the folder structure more manageable, the
 * species files for each creature are stored in a subfolder named Creatures.
 * Thus, creating the Species for the file Hop.txt will causes the program to
 * read in "Creatures/Hop.txt".
 * 
 * <p>
 * 
 * Note: The instruction addresses start at one, not zero.
 */

public class Species {
	
	private ArrayList<String> fileLines;
	private ArrayList<Instruction> instructions;
	/**
	 * Create a species for the given file. 
	 * @param fileName the name of the file containing the data for the species
	 * @pre fileName exists in the Creature subdirectory.
	 */
	public Species(String fileName) {
		fileLines = new ArrayList<String>();
		
		// scanner to read files
		Scanner s;
		try {
			
			// adds every line to file
			s = new Scanner(new File("src/Creatures/" + fileName));
			while (s.hasNextLine()) {
				String line = s.nextLine();
				if (line.equals("")) {
					break;
				}
				fileLines.add(line);
			}
		}
		catch (FileNotFoundException e) {
			System.out.println("File not found.");
		}
		
		instructions = new ArrayList<Instruction>();
		for(int i = 2; i < fileLines.size(); i++) {
			
			// every line from 2 onwards is an instruction
			String instruction = fileLines.get(i);
			String[] instructionParts = instruction.split(" ");
			int opcode = 0;
			int address = 0;
			
			if (instructionParts.length == 2) {
				address = Integer.parseInt(instructionParts[1]);
//				System.out.println("address =" + address);			
			}
			
			// converts instructions to opcode and adds them into instructions
			switch(instructionParts[0].toUpperCase()) {
				case "HOP":
					opcode = Instruction.HOP;
					instructions.add(new Instruction(opcode, address));
					break;
				case "LEFT":
					opcode = Instruction.LEFT;
					instructions.add(new Instruction(opcode, address));
					break;
				case "RIGHT":
					opcode = Instruction.RIGHT;
					instructions.add(new Instruction(opcode, address));
					break;
				case "INFECT":
					opcode = Instruction.INFECT;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFEMPTY":
					opcode = Instruction.IFEMPTY;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFWALL":
					opcode = Instruction.IFWALL;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFSAME":
					opcode = Instruction.IFSAME;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFENEMY":
					opcode = Instruction.IFENEMY;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFRANDOM":
					opcode = Instruction.IFRANDOM;
					instructions.add(new Instruction(opcode, address));
					break;
				case "GO":
					opcode = Instruction.GO;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFTWOENEMY":
					opcode = Instruction.IFTWOENEMY;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFEQ":
					opcode = Instruction.IFEQ;
					instructions.add(new Instruction(opcode, address));
					break;
				case "INC":
					opcode = Instruction.INC;
					instructions.add(new Instruction(opcode, address));
					break;
				case "DEC":
					opcode = Instruction.DEC;
					instructions.add(new Instruction(opcode, address));
					break;
				case "SET":
					opcode = Instruction.SET;
					instructions.add(new Instruction(opcode, address));
					break;
					
				// extension: better eyesight
				case "IFENEMYLEFT":
					opcode = Instruction.IFENEMYLEFT;
					instructions.add(new Instruction(opcode, address));
					break;
				case "IFENEMYRIGHT":
					opcode = Instruction.IFENEMYRIGHT;
					instructions.add(new Instruction(opcode, address));
					break;
				default :
					break;
			}
		}
	}

	/**
	 * Return the name of the species.
	 */
	// first line in fileLines is name
	public String getName() {
		return fileLines.get(0);
	}

	/**
	 * Return the color of the species.
	 */
	// second line in fileLines is color
	public String getColor() {
		return fileLines.get(1);
	}

	/**
	 * Return the number of instructions in the program.
	 */
	public int programSize() {
		return instructions.size();
	}

	/**
	 * Return an instruction from the program. 
	 * @pre 1 <= i <= programSize().
	 * @post returns instruction i of the program.
	 */
	// -1 because it's 1-indexed
	public Instruction programStep(int i) {
		return instructions.get(i-1);
	}

	/**
	 * Return a String representation of the program.
	 */
	// adds every line and returns string
	public String programToString() {
		String s = "";
		for(int i = 0; i < fileLines.size(); i++) {
			s += fileLines.get(i);
			s += '\n';
		}
		return s;
	}
	
	public static void main(String args[]) {
		
		// flytrap
		Species f = new Species("Flytrap.txt");
		
		// programToString and for loop with program sizes should print the exact same except the name and color
		System.out.println(f.programToString());
		for (int i = 1; i <= f.programSize(); i++) {
			System.out.println(f.programStep(i));
		}
		System.out.println();
		System.out.println("Name: " + f.getName());
		System.out.println("Color: " + f.getColor());
		System.out.println("Size: " + f.programSize());
		
		// rover
		System.out.println();
		Species r = new Species("Rover.txt");
		
		// programToString and for loop with program sizes should print the exact same except the name and color
		System.out.println(r.programToString());
		for (int i = 1; i <= r.programSize(); i++) {
			System.out.println(r.programStep(i));
		}
		System.out.println();
		System.out.println("Name: " + r.getName());
		System.out.println("Color: " + r.getColor());
		System.out.println("Size: " + r.programSize());
		
		// hop
		System.out.println();
		Species h = new Species("Hop.txt");
		
		// programToString and for loop with program sizes should print the exact same except the name and color
		System.out.println(h.programToString());
		for (int i = 1; i <= h.programSize(); i++) {
			System.out.println(h.programStep(i));
		}
		System.out.println("Name: " + h.getName());
		System.out.println("Color: " + h.getColor());
		System.out.println("Size: " + h.programSize());
		
		// food
		System.out.println();
		Species food = new Species("Food.txt");
		
		// programToString and for loop with program sizes should print the exact same except the name and color
		System.out.println(food.programToString());
		for (int i = 1; i <= food.programSize(); i++) {
			System.out.println(food.programStep(i));
		}
		System.out.println("Name: " + food.getName());
		System.out.println("Color: " + food.getColor());
		System.out.println("Size: " + food.programSize());


	}
}
