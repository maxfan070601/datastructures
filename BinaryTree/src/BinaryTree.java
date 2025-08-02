import structure5.AbstractIterator;
import java.util.*;


public class BinaryTree<E> {
	
	enum ItType {LEVEL, PRE, POST, IN}
	
	public class InOrderIterator extends AbstractIterator<BinaryTree<E>> {

		private BinaryTree<E> root;
		private Stack<BinaryTree<E>> todo;
		
		public InOrderIterator(BinaryTree<E> root) {
			this.root = root;
			reset();
		}
		
		public BinaryTree<E> get() {
			return todo.peek();
		}

		public boolean hasNext() {
			return !todo.isEmpty();
		}
		
		public BinaryTree<E> next() {
			BinaryTree<E> result = todo.pop();
			BinaryTree<E> current = result.getRight();
			if (!result.getRight().isEmpty()) {
				do {
					todo.push(current);
					current = current.getLeft();
				} while (!current.isEmpty());
			}
			return result;
		}

		public void reset() {
			todo = new Stack<BinaryTree<E>>();
			BinaryTree<E> current = root;
			do {
				todo.push(current);
				current = current.getLeft();
			} while (!current.isEmpty());
			
		}
		
	}
	public class LevelOrderIterator extends AbstractIterator<BinaryTree<E>> {
		
		private Queue<BinaryTree<E>> todo;
		private BinaryTree<E> root;
		
		public LevelOrderIterator(BinaryTree<E> root) {
			this.root = root;
			reset();
			todo = new LinkedList<BinaryTree<E>>();
			todo.add(root);
		}
		
		public BinaryTree<E> get() {
			return todo.peek();
		}
		
		public boolean hasNext() {
			return !todo.isEmpty();
		}

		public BinaryTree<E> next() {
			BinaryTree<E> result = todo.remove();
			if (!result.getLeft().isEmpty()) {
				todo.add(result.getLeft());
			}
			if (!result.getRight().isEmpty()) {
				todo.add(result.getRight());
			}
			return result;
		}

		public void reset() {
			todo = new LinkedList<BinaryTree<E>>();
			
		}
	}
	
	public static class IterativeBinaryTree<E> {
		private Vector<E> data;
		
		// empty tree
		public IterativeBinaryTree() {
			data = new Vector<E>();
			data.add(null);
		}
		
		// tree with root
		public IterativeBinaryTree(E root) {
			data = new Vector<E>();
			data.add(root);
		}
		
		public E getData(int index) {
			if (index < data.size()) {
				return data.get(index);
			} else {
				return null;
			}
		}
		
		public E getLeft(int index) {
			if (2*index+1 < data.size()) {
				return data.get(2*index+1);
			} else {
				return null;
			}
		}
		
		public E getRight(int index) {
			if (2*(index+1) < data.size()) {
				return data.get(2*(index+1));
			} else {
				return null;
			}
		}
		
		public boolean isEmpty() {
			return size() == 0;
		}
		
		public E getParent(int index) {
			if (index == 0) {
				return null;
			}
			return data.get((index-1)/2);
		}
		
		public int size() {
			int count = 0;
			for (int i = 0; i < data.size(); i++) {
				if (data.get(i) != null) {
					count ++;
				}
			}
			return count;
		}
		
		public int height() {
	        return (data.size() % 2) + 1;
	    }
		
		public int depth(int index) {
	        int depth = 0;
	        while (index != 0) {
	            index = (index - 1) / 2;
	            depth++;
	        }
	        return depth;
	    }	
		
		public int degreeHelper(int index) {
	        int degree = 0;
	        if (getLeft(index) != null) {
	            degree++;
	        }
	        if (getRight(index) != null) {
	            degree++;
	        }
	        return degree;
	    }
		
		public int degree() {
		    int max = 0;
		    for (int i = 0; i < data.size(); i++) {
		        int current = degreeHelper(i);
		        if (current > max) {
		            max = current;
		        }
		    }
		    return max;
		}
		
		public void setLeft(int index, E value) {
	        if (2*index+1 >= data.size()) {
	            for (int i=data.size(); i <= 2*index+1; i++) {
	            	data.add(null);
	            }
	        data.set(2*index+1, value);
	        }
		}
		
        public void setRight(int index, E value) {
	        if (2*(index+1) >= data.size()) {
	            for (int i=data.size(); i <= 2*(index+1); i++) {
	            	data.add(null);
	            }
	        data.set(2*(index+1), value);
	        }
        }
	}
	
	BinaryTree<E> left;
	BinaryTree<E> right;
	BinaryTree<E> parent;
	E data;
	
	public static final BinaryTree EMPTY = new BinaryTree();
	
	// constructor for empty tree
	public BinaryTree() {
	}
	
	// constructor for leaves
	public BinaryTree(E data) {
		this.data = data;
		this.left = this.right = EMPTY;
	}
	
	public BinaryTree(E data, BinaryTree<E> left, BinaryTree<E> right) {
		this.data = data;
		this.left = left;
		this.right = right;
		left.setParent(this);
		right.setParent(this);
	}
	
	protected void setParent(BinaryTree<E> parent) {
		this.parent = parent;
	}
	
	public E getData() {
		return data;
	}
	
	public BinaryTree<E> getLeft() {
		return left;
	}
	
	public BinaryTree<E> getRight() {
		return right;
	}
	
	public BinaryTree<E> getParent() {
		return parent;
	}
	
	public boolean isEmpty() {
		return size() == 0;
	}
	
	public int size() {
		if (data == null) return 0;
		return 1 + left.size() + right.size();
	}
	
	public int height() {
		if (isEmpty()) return 0;
		return Math.max(left.height(), right.height()) + 1;
	}
	
	public int degree() {
		if (isEmpty()) return 0;
		else if (!left.isEmpty() && !right.isEmpty()) {
			return 2;
		} else if (!left.isEmpty()) {
			return left.degree();
		} else {
			return right.degree();
		}
	}
	
	public int depth() {
		if (parent == null) {
			return 0;
		}
		return parent.depth() + 1;
	}
	
	public Iterator<BinaryTree<E>> iterator(ItType t) {
		if (t == ItType.LEVEL) 
			return new LevelOrderIterator(this);
		else if (t == ItType.IN)
			return new InOrderIterator(this);
		else {
			return new InOrderIterator(this);
		}
	}
	
	public boolean equals(BinaryTree<E> tree) {
		return equalsCheck(this, tree);
	}
	
	public boolean equalsCheck(BinaryTree<E> t1, BinaryTree<E> t2) {
		if (t1.isEmpty() && t2.isEmpty()) {
	        return true;
	    } else if (t1.isEmpty() || t2.isEmpty()) {
	        return false;
	    } else if (!t1.getData().equals(t2.getData())) {
	        return false;
	    } else {
	    	return (equalsCheck(t1.getLeft(), t2.getLeft()) && equalsCheck(t1.getRight(), t2.getRight()));
	    }
	}
	
	public BinaryTree<E> copy(BinaryTree<E> original) {
		if (original.isEmpty()) {
			return EMPTY;
		}
		BinaryTree<E> copy = new BinaryTree<E>(original.getData());	
		copy.left = copy(original.getLeft());
		copy.right = copy(original.getRight());
		return copy;
	}
	
	public static void main(String[] args) {
//		BinaryTree<Integer> t1 = new BinaryTree<Integer>(1);
//		BinaryTree<Integer> t2 = new BinaryTree<Integer>(4);
//		t1 = new BinaryTree<Integer>(3, t1, t2);
//		t2 = new BinaryTree<Integer>(7);
//		t1 = new BinaryTree<Integer>(5, t1, t2);
		BinaryTree<Integer> t3 = new BinaryTree<Integer>(1);
		BinaryTree<Integer> t4 = new BinaryTree<Integer>(4);
		t3 = new BinaryTree<Integer>(3, t3, t4);
		t4 = new BinaryTree<Integer>(7);
		t3 = new BinaryTree<Integer>(5, t3, t4);
//		System.out.println("Degree: " + t1.degree());
//		System.out.println("Height: " + t1.height());
//		System.out.println("Size: " + t1.size());
//		System.out.println("Depth of left leaf : " + t1.getLeft().getLeft().depth());
//		System.out.println("Elements in Level Order: ");
//		Iterator<BinaryTree<Integer>> loi = t1.iterator(ItType.LEVEL);
//		while (loi.hasNext()) {
//			System.out.println(loi.next().getData() + " ");
//		}
//		Iterator<BinaryTree<Integer>> ioi = t1.iterator(ItType.IN);
//		while (ioi.hasNext()) {
//			System.out.println(ioi.next().getData() + " ");
//		}
//		
//		System.out.println(t1.equals(t3));
		BinaryTree<Integer> t5 = new BinaryTree<Integer>();
		Iterator<BinaryTree<Integer>> loi3 = t3.iterator(ItType.LEVEL);
		while (loi3.hasNext()) {
			System.out.println(loi3.next().getData() + " ");
		}
		
		t5 = t5.copy(t3);
		
		Iterator<BinaryTree<Integer>> loi5 = t5.iterator(ItType.LEVEL);
		while (loi5.hasNext()) {
			System.out.println(loi5.next().getData() + " ");
		}
		
		System.out.println(t3.equals(t5));
		BinaryTree<Integer> t6 = new BinaryTree<Integer>();
		BinaryTree<Integer> t7 = new BinaryTree<Integer>(5, t3, t4);
		System.out.println(t6.equals(t7));
		System.out.println(t5.equals(t7));
		
		
		// iterative tests
		IterativeBinaryTree<Integer> t8 = new IterativeBinaryTree<Integer>();
		t8.setLeft(0, 1);
        t8.setRight(0, 2);
        t8.setLeft(1, 3);
        t8.setRight(1, 4);
		System.out.println(t8.size());
		System.out.println(t8.height());
        System.out.println(t8.depth(3));
        System.out.println(t8.getParent(3));
        System.out.println(t8.degree());

		
	}
}
