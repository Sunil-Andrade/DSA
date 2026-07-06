
class DNF {
    public static void main(String[] args) {
        int[] arr = { 9, 7, 8, 9, 8, 7 };

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {

            if (arr[mid] == 9) {
                swap(mid, high, arr);
                high--;
            }

            else if (arr[mid] == 7) {
                swap(low, mid, arr);
                low++;
                mid++;
            } else {
                mid++;
            }

        }

        for (int ele : arr) {
            System.out.print(ele + "\t");
        }
        System.out.println();

    }

    static void swap(int a, int b, int[] arr) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

}