// Thought Questions 
//
// 3.4: setSize is useful for when you want to add a certain element at a certain index of a Vector that
// you haven't set a size for and you don't want to add immediately to the end of the Vector. Since the
// function only adds to the very end of the Vector, if you want to add one 3 elements away from the end,
// for example, you would have to add 2 null objects then add the element. It's possible to set the size 
// of the Vector without using setSize by using the add() method and adding null to add how many more 
// elements you need, and using remove() method to remove elements to set the size.
//
// 3.6: BitVector is better than Vector for storing only booleans for two reasons:
// First, if you are already only storing booleans in the BitVector, you can keep track of 
// your code better and prevent errors because it will display an error message when you try to
// add a non-boolean. This makes your code more organized and prevents certain errors.

// Second, storing booleans in a BitVector requires less memory than storing all
// types of Objects in a vector. Specifically, storing a boolean you can store as 0 or 1,
// which is just one bit. However, if you want to store a general Vector, it would more than 
// that because other types of data, such as numbers and letters, would take a byte per character.
// In the general case, any special-purpose vector is better than an overall vector if you 
// are only storing data of that specific type.
// 
// 3.8: Hypothetically, if we had a precisely sized array of length n, every time the array
// length increases you need to make a new array with length n + 1. You also need to copy over the
// n elements. If you do this all the way from 0 to n, it becomes the following sum:
// 1 + 2 + 3 + ... + (n - 2) + (n - 1).
// If you add these numbers you find that the sum is just n^2/2, by adding all the first and last elements.
// In the grand scheme of things, the /2 is not as important as the n^2, and the power of the elements is 
// overall n^2.

import java.io.*;
import java.util.*;


public class ReverseFile {
	public static void main(String[] args) {
		// ArrayList of strings
		ArrayList<String> as = new ArrayList<String>();
		
		// initializes scanner that reads stdin or file
        Scanner s = new Scanner(System.in);
        
        // makes a File object if command line argument is specified
        if (args.length > 0) {
        	try {
        		File f = new File(args[0]);
                s = new Scanner(f);
             } 
        	// catches exceptions for no file and other errors
        	catch (FileNotFoundException e) {
                System.out.println("File not found");
            } 
        	catch (Exception e) {
                System.out.println("Something else went wrong.");
                e.printStackTrace();
            }
        }
    	// fills the arraylist of strings with each line
    	while (s.hasNextLine()) {
            as.add(s.nextLine());
        }

       
        for (int i=as.size()-1; i>=0; i--) {
        	
        	// gets words by splitting the lines at their spaces
        	String[] words = as.get(i).split(" ");
        	String line = "";
        	
        	// loops through, adds words and spaces for every word except the last
        	for (int j=words.length-1; j>=0; j--) {
        		line += words[j];
        		if (j != 0) {
        			line += " ";
        		}
        	}
        	// prints out each line
        	System.out.println(line);
        }
	}
}