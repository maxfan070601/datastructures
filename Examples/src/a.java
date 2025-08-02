import java.util.ArrayList;


public class a {
	public static void main(String[] args) {
//		int[][] a = new int[3][5];
//		int[][] b = new int[4][];
//		int[] b0 = {1, 2, 3};
//		int[] b1 = {4, 5};
//		int[] b2 = {6, 7, 8, 9};
//		int[] b3 = {10};
//		b[0] = b0;
//		b[1] = b1;
//		b[2] = b2;
//		b[3] = b3;
//		if (a.length > b.length) {
//			System.out.println("A is bigger");
//		}
//		else {
//			System.out.println("A is not bigger");
//		}
//		
//		ArrayList<ArrayList<Integer>> m = new ArrayList<ArrayList<Integer>>();
//		m.add(new ArrayList<Integer>());
//		m.add(new ArrayList<Integer>());
//		m.get(0).add(1);
//		m.get(0).add(2);
//		m.get(1).add(3);
		
		int[][] a = new int[3][];
		int[][] b = new int[4][];
		a[0] = new int[4];
		b[1] = a[0];
		
		for(int row=0; row<a.length; row++) {
			for(int col=0; col<a[row].length; col++) {
				System.out.print(a[row][col] + ' ');
			}
		}
		System.out.println();
		
	}
}
