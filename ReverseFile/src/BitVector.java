// sources: java structures textbook for guidance on the Vector class

public class BitVector {
	protected boolean elementData[];
    protected int elementCount;
    protected int capacityIncrement;
    protected int initialCapacity;
    
    
    public BitVector() {
		elementCount = 0;
    	elementData = new boolean[10];
	}
    
	public BitVector(int initialCapacity) {
		elementCount = 0;
    	elementData = new boolean[initialCapacity];
	}
	
	public boolean get(int index) {
		// pre: 0 <= index < size
		return elementData[index];
	}
	
	public boolean set(int index, boolean bool) {
		// pre: 0 <= index < size
		boolean previous = elementData[index];
		elementData[index] = bool;
		return previous;
	}
	
    public void add(boolean bool) {
	// adds new element to end of vector
		ensureCapacity(elementCount+1);
		elementData[elementCount] = bool;
		elementCount++;
	}
    
    public void add(int index, boolean bool) {
    	// pre: 0 <= index < size
    	// moving elements from index to size()-1 to right, iterates backwards to prevent overlapping data
    	ensureCapacity(elementCount+1);
    	for (int i = elementCount; i > index; i--) {
    		elementData[i] = elementData[i-1];
    	}
		elementData[index] = bool;
		elementCount++;
	}
    
    public boolean remove(int index) {
    	// pre: 0 <= index < size
    	boolean result = get(index);
        elementCount--;
        while (index < elementCount) {
        	elementData[index] = elementData[index+1];
        	index++;
        }
        elementData[elementCount] = false; // can only be true or false so will just have to leave it like this
        return result;
       }
    
    public boolean isEmpty() {
    	return elementCount == 0;
    }
    
	public int size() {
		return elementCount;
	}
    
    
    public void ensureCapacity(int minCapacity) {
    	if (elementData.length < minCapacity) {
    		int newLength = elementData.length; // initial guess
    		if (capacityIncrement == 0) {
    		// if increment is 0, doubles 
    			if (newLength == 0) {
    				newLength = 1;
    			}
    			while (newLength < minCapacity) {
    				newLength *= 2;
    			}
    		} else {
    		// if increment != 0, increments
    			while (newLength < minCapacity) {
    				newLength += capacityIncrement;
    			}
    		}
    		
    		// copies all the information to new array
    		boolean newElementData[] = new boolean[newLength];
        	for (int i = 0; i < elementCount; i++) {
        		newElementData[i] = elementData[i];
        		}
        		elementData = newElementData;
    	}
    }
    
    public static void main(String args[]) {
    	BitVector b = new BitVector();
    	b.add(false);
    }
}
