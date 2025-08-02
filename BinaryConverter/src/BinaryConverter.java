import java.util.Scanner;

public class BinaryConverter {

	public static void main(String[] args) {
		System.out.println("Please enter a number: ");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		int[] a = new int[32];
		String str = "";
		while(n != 0) {
			str = (n % 2) + str;
			n = n/2;
		}
		System.out.println("0b" + str);
//		System.out.println("You just entered " + n);
//		int[] a = new int[5];
//		for(int i=0; i<a.length; i++) {
//			System.out.println(a[i]);
//		}
//		String s1 = s.nextLine();
//		for(int j=0; j<s1.length(); j++) {
//			System.out.println((char)s1.charAt(j));
//		}
		
	}
}
