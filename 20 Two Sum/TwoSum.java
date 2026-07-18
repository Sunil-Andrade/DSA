
import java.util.ArrayList;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] num = { 2, 7, 11, 15 };

        int target = 18;

        HashMap<Integer, Integer> hm = new HashMap<>();

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0; i < num.length; i++) {
            int needed = target - num[i];

            if (hm.containsKey(needed)) {
                arr.add(hm.get(needed));
                arr.add(i);
                return;
            } else {
                hm.put(num[i], i);
            }
        }

        for (int elem : arr) {
            System.out.println(elem);
        }

    }
}
