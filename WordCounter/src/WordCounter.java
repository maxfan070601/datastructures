import java.util.Scanner;
import java.util.HashMap;
import java.util.Set;

public class WordCounter {
	
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		HashMap<String, Integer> counts = new HashMap<String, Integer>();
		while (s.hasNext()) {
			String str = s.next();
//			counts.put(str, counts.getOrDefault(str, 0) + 1);
			if (counts.containsKey(str)) {
				counts.put(str, counts.get(str)+1);
			} else {
				counts.put(str, 1);
			}
		}
		
		int largestCount = 0;
		String mostCommonWord = null;
		Set<String> keys = counts.keySet();
		for(String key: keys) {
			int count = counts.get(key);
			if (count > largestCount) {
				largestCount = count;
				mostCommonWord = key;
			}
		}
		System.out.println("The most common word was " + mostCommonWord);
	}
}
