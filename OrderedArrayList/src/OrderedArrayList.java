import java.util.*;
import java.util.function.*;


public class OrderedArrayList<E extends Comparable<E>> implements Collection<E>{
	
	protected ArrayList<E> a;
	protected Comparator<E> c;
	
	/* Constructors */
	public OrderedArrayList() {
		a = new ArrayList<E>();
	}
	
	public OrderedArrayList(Comparator<E> comparator) {
		this();
		c = comparator;
	}
	
	protected int compare(E e1, E e2) {
		if(c != null) {
			return c.compare(e1, e2);
		} else {
			return e1.compareTo(e2);
		}
	}
	
	/* Need to Change Functionality */
	public boolean add(E e) {
		int i = 0;
		while(i < a.size()) {
			if(compare(a.get(i), e) > 0) {
				a.add(i,e);
				return true;
			}
			i++;
		}
		a.add(e);
		return true;
	}
	
	public boolean addAll(Collection<? extends E> c) {
		for(E e : c) add(e);
		return true;
	}
	
	public boolean equals(Object o) {
		if(o instanceof OrderedArrayList) {
			OrderedArrayList o1 = (OrderedArrayList) o;
			return o1.a.equals(a) && 
					(o1.c == null && c==null) || 
					(o1.c != null && c!=null && o1.c.equals(c));
			
		} else return false;
	}
	
	public Object clone() {
		OrderedArrayList<E> o = new OrderedArrayList<E>();
		o.a = (ArrayList<E>)a.clone();
		o.c = c;
		return o;
	}
	
	/* Should Change Functionality */
	public boolean contains(Object o) {
		return binarySearch(o) != -1;
	}
	
	public int indexOf(Object o) {
		int index = binarySearch(o);
		if(index == -1) return -1;
		while(index >= 0 && get(index).equals(o)) {
			index = index - 1;
		}
		return index+1;
	}
	
	public int lastIndexOf(Object o) {
		int index = binarySearch(o);
		if(index == -1) return -1;
		while(index > -1 && index < size() && get(index).equals(o)) {
			index = index + 1;
		}
		return index-1;
	}
	
	public boolean remove(Object o) {
		int index = indexOf(o);
		if(index >= 0) {
			a.remove(index);
			return true;
		}
		return false;
	}
	
	public int binarySearch(Object o) {
		try {
			E e = (E) o;
			// Add Binary Search Code
			int low = 0;
			int high = a.size();
			while (low < high) {
				int mid = (low + high) / 2;
				int compare = compare(e, a.get(mid));
				if (compare < 0) {
					high = mid;
				} else if (compare > 0) {
					low = mid + 1;
				} else {
					return mid;
				}
				
			}
			return -1;
		} catch (Exception exception) {
			return -1;
		}
	}

	/* Need to Remove 
	public void add(int index, E element) {}
	public boolean addAll(int index, Collection<? extends E> c) {}
	public set(int index, E element) {}
	public void replaceAll(UnaryOperator<E> operator) {}
	public void sort(Comparator<? super E> c) {}
	*/

	/* Can Delegate */
	public boolean containsAll(Collection<?> c) {return a.containsAll(c);}
	public void clear() {a.clear();}
	public boolean isEmpty() {return a.isEmpty();}
	public E get(int index) {return a.get(index);}
	public int hashCode() { return a.hashCode();}
	public void ensureCapacity(int minCapacity) { a.ensureCapacity(minCapacity);}
	public void forEach(Consumer<? super E> action) {a.forEach(action);}
	public Iterator<E> iterator(){ return a.iterator();}
	public ListIterator<E> listIterator(){ return a.listIterator(); }
	public ListIterator<E> listIterator(int index){ return a.listIterator(index);}
	public E remove(int index) {return a.remove(index);};
	public boolean removeIf(Predicate<? super E> filter){ return a.removeIf(filter);}
	public boolean removeAll(Collection<?> c) { return a.removeAll(c);}
	public boolean retainAll(Collection<?> c) {return a.retainAll(c);}
	public int size() { return a.size(); }
	public Spliterator<E> spliterator() { return a.spliterator();}
	public List<E> subList(int fromIndex, int toIndex) { return a.subList(fromIndex, toIndex);}
	public Object[] toArray(){return a.toArray();}
	public <T> T[] toArray(T[] a) { return this.a.toArray(a);}
	public void trimToSize() { a.trimToSize();}
	public String toString() {return a.toString();}

	public static void main(String[] args) {
		OrderedArrayList<Integer> a = new OrderedArrayList<Integer>();
		a.add(2);
		a.add(5);
		a.add(9);
		a.add(3);
		a.add(3);
		System.out.println(a);
		Object o1 = Integer.valueOf(2);
		Object o2 = Integer.valueOf(3);
		Object o3 = Integer.valueOf(7);
		Object o4 = Integer.valueOf(9);
		System.out.println("Check 1: " + a.contains(o1));
		System.out.println("Check 2: " + (a.indexOf(o2) == 1) );
		System.out.println("Check 3: " + (a.lastIndexOf(o2) == 2) );
		System.out.println("Check 4: " + (a.remove(o2)) );
//		System.out.println(a);
//		System.out.println(a.indexOf(o4));
		System.out.println("Check 5: " + (a.indexOf(o4) == 3));
		
	}
}