
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Anagram {
    public static void main(String[] args) {
        String[] arr = { "ant", "nat" };
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (String d : arr) {
            char[] t = d.toCharArray();

            Arrays.sort(t);

            String sort = new String(t);

            if (!map.containsKey(sort)) {
                map.put(sort, new ArrayList<>());
            }

            map.get(sort).add(d);
        }

    }
}
