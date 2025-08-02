import java.util.ArrayList;
import java.util.Scanner;

public class TextLife {

    public static int validateLine(char[] line, int cols) {
	if(cols != -1 && cols != line.length) {
	    System.err.println("You must enter a rectangular board.");
	    System.exit(1);
	}
	for(char c : line) {
	    if(c != '.' && c != '+') {
		System.err.println("Only plusses and periods are allowed.");
		System.exit(1);
	    } 
	}
	return line.length;
    }

    public static void printBoard(ArrayList<char[]> board) {
	for(char[] row : board) System.out.println(new String(row));
    }

    public static boolean isAlive(ArrayList<char[]> board, int row, int col) {
	if(row < 0 || row >= board.size() || col < 0 || col >= board.get(0).length) return false;
	else return board.get(row)[col] == '+';
    }

    public static char getStatus(ArrayList<char[]> board, int row, int col) {
	int liveNeighbors = 0;
	for(int dr=-1; dr<2; dr++) {
	    for(int dc=-1; dc<2; dc++) {
		if( !(dr == 0 && dc == 0) && isAlive(board, row + dr, col + dc) )
		    liveNeighbors++;
	    }
	}
	//System.out.println("(" + row + "," + col + "): " + liveNeighbors);
	if (liveNeighbors >= 4 || liveNeighbors <= 1) return '.';
	else if (liveNeighbors == 3) return '+';
	else return board.get(row)[col];
    }

    public static ArrayList<char[]> getNextIteration(ArrayList<char[]> board) {
	ArrayList<char[]> result = new ArrayList<char[]>();
	
	for(int r = 0; r<board.size(); r++) {
	    char[] oldRow = board.get(r);
	    char[] newRow = new char[oldRow.length];
	    for(int c=0; c<oldRow.length; c++){
		newRow[c] = getStatus(board, r, c);
	    }
	    result.add(newRow);
	}

	return result;
    }

    public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
	
		System.out.println("Enter the number of iterations to play: ");
		int iterations = s.nextInt();
		s.nextLine();
		    
		System.out.println("Enter the initial board configuration.");
		System.out.println("Use periods for dead cells and plus signs for live ones.");
		System.out.println("Do not include spaces and use Control+D when done:");
		
		ArrayList<char[]> board = new ArrayList<char[]>();
		int cols = -1;
	
		while(s.hasNextLine()) {
		    String l = s.nextLine();
		    char[] a = l.toCharArray();
		    cols = validateLine(a, cols);
		    board.add(a);
		}

	//System.out.println("Initial board: " );
	//printBoard(board);

	for(int i = 0; i<iterations; i++) {
	    System.out.println("After " + (i+1) + " iterations: ");
	    board = getNextIteration(board);
	    printBoard(board);
	}
    }
}