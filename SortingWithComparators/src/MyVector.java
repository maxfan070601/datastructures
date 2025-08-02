import java.util.Comparator;
import structure5.*;


public class MyVector<T> extends Vector<T> {
	
	public MyVector() {
		super();
	}
	
	public void sort(Comparator<T> c) {
		int numSorted = 0;
		int index;
		while (numSorted < size()) {
			T temp = (T) get(numSorted);
			for (index = numSorted; index > 0; index--) {
				if (c.compare(temp, (T)get(index - 1)) < 0) {
					set(index, get(index - 1));
				} else {
					break;
				}
			}
			set(index, temp);
			numSorted++;
		}
	}	
}
