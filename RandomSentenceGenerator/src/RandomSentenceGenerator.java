import java.io.*;
import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.*;

public class RandomSentenceGenerator {
	public static DefinitionTable parseGrammar(Scanner s) {
		DefinitionTable table = new DefinitionTable();
		String raw = "";
		
		while (s.hasNextLine()) {
			raw += s.nextLine() + " ";
		}
		
		raw = raw.trim().replace("\n", " ");
		String[] rules = raw.split(";");
		
		for (String rule: rules) {
			int mid = rule.indexOf('=');
			String nonTerminal = rule.substring(0, mid).trim();
			String rawProductions = rule.substring(mid + 1).trim();
			
			Definition definition = new Definition();
			String[] productions = rawProductions.split("\\|");
			
			for (String production: productions) {
				production = production.trim();
				if (!production.isEmpty()) {
					String[] words = production.trim().split(" ");
					Vector<String> productionVector = new Vector<>();
					for (String word: words) {
					    productionVector.add(word.trim());
					}
                    definition.add(productionVector);
				}
			}
			table.add(nonTerminal, definition);
		}
		return table;
	}
	
	public static String expandWord(DefinitionTable table, String s) {
		if (s.isEmpty()) {
			return "";
		}
		if (s.charAt(0) == '<') {
			Definition d = table.get(s);
			Vector<String> production = d.getRandom();
			String result = "";
			for (String word: production) {
				String expanded = expandWord(table, word);
				result += expanded;
			}
			return result;
		} else {
			Pattern p = Pattern.compile("[A-Za-z].*");
			Matcher m = p.matcher(s);
			if (m.matches()) {
				return " " + s;
			} else {
				return s;
			}
		}
	}
	
	public static String expand(DefinitionTable table) {
//		System.out.println(table);
		Definition start = table.get("<start>");
		if (start == null) {
			return "Error: no start found";
		}
		Vector<String> production = start.getRandom();
		String result = expandWord(table, production.get(0)).trim();
		for (int i = 1; i < production.size(); i++) {
			result += expandWord(table, production.get(i));
		}
		return result.replace("\\ ", "\n");
	}
	
	public static void main(String[] args) {
		DefinitionTable table = null;
        if (args.length > 0) {
            try {
                File g = new File("college-rejection-letter.g");
                Scanner s = new Scanner(g);
                table = parseGrammar(s);
                String sentence = expand(table);
                System.out.println(sentence);

            } catch (FileNotFoundException e) {
                System.err.println("Error: The grammar file '" + args[0] + "' was not found.");
            }
        }
	}
}
