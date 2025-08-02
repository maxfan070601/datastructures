import java.util.HashMap;
import java.util.Map;

public class DefinitionTable {
    private Map<String, Definition> table;

    public DefinitionTable() {
        this.table = new HashMap<>();
    }

    public void add(String s, Definition d) {
        table.put(s, d);
    }

    public Definition get(String s) {
        return table.get(s);
    }
    
    public String toString() {
    	return table.toString();
    }
}