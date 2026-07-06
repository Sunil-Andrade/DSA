
public class MooreAlgo {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 3, 3 };

        int candidate = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (count == 0) {
                candidate = arr[i];
            }

            if (arr[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }
        if (count > arr.length / 2)
            System.out.println(candidate);
        else
            System.out.println("No majority");
    }
}

/*
 * brute force
 * int[] arr = { 3, 3, 4, 2, 4, 4, 2, 4, 4 };
 * int ma = 0;
 * for (int i = 0; i < arr.length; i++) {
 * 
 * int count = 0;
 * for (int j = 0; j < arr.length; j++) {
 * if (arr[i] == arr[j]) {
 * count++;
 * }
 * if (count > arr.length / 2) {
 * ma = arr[i];
 * }
 * }
 * }
 * 
 * System.out.println(ma);
 */