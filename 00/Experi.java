
import java.util.HashMap;

public class Experi {
    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("A", 10);
        map.put("B", 20);
        map.put("A", 30);

        System.out.println(map.size());
        System.out.println(map.get("A"));
    }
}
