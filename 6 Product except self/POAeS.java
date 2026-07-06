
public class POAeS {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };

        int[] answer = new int[arr.length];

        answer[0] = 1;
        for (int i = 1; i < arr.length; i++) {
            answer[i] = answer[i - 1] * arr[i - 1];
        }

        int right = 1;
        //since right is just holding the product of 
        // previos number and we only need that no need of using an array for that
        
        for (int i = arr.length - 2; i >= 0; i--) {
            right = right * arr[i + 1];
            answer[i] *= right;
        }

        for (int e : arr) {
            System.err.print(e + "\t");
        }
        System.err.println("\n");
        for (int e : answer) {
            System.err.print(e + "\t");
        }

    }
}


//since right most has all the muliple covered u dont need to touch them same
//goes for right as wee see [1,_,_,_]its right most is like all multiple only