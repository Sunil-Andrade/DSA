
import java.util.HashSet;

class ContainsDuplicate {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 1 };
        HashSet<Integer> hashSet = new HashSet<>();

        boolean repeat = false;

        for (int i = 0; i < arr.length; i++) {
            if (hashSet.contains(arr[i])) {
                repeat = true;
                break;
            } else {
                hashSet.add(arr[i]);
            }
        }

        if (repeat)
            System.out.println("Yes");

    }
}