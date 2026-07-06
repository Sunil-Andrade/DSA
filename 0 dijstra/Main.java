package dijstra;

import java.util.Scanner;

class Main {

    int MAX = 99;

    public void dsj(int[][] arr, int n, int sorce) {
        int[] distance = new int[n];
        boolean[] visted = new boolean[n];
        for (int i = 0; i < n; i++) {

            distance[i] = MAX;
            visted[i] = false;
        }

        distance[sorce] = 0;

        for (int i = 0; i < n; i++) {

            int u = findMin(n, visted, distance);

            if (u == -1) {
                break;
            }

            visted[u] = true;

            for (int v = 0; v < n; v++) {
                if (!visted[v] && arr[u][v] != MAX) {
                    int newDisance = distance[u] + arr[u][v];
                    if (newDisance < distance[v]) {
                        distance[v] = newDisance;
                    }
                }
            }

        }

        for (int i = 0; i < n; i++) {

            System.out.print(distance[i] + "\t");

        }

    }

    int findMin(int n, boolean[] visted, int[] distance) {
        int minValue = MAX;
        int minIndex = -1;

        for (int i = 0; i < n; i++) {
            if (!visted[i] && minValue > distance[i]) {
                minValue = distance[i];
                minIndex = i;
            }
        }
        return minIndex;
    }

    public static void main(String[] args) {
        System.out.println("Hello WOrld");
        Main ds = new Main();

        Scanner sc = new Scanner(System.in);
        String[] nodes = { "A", "B", "C", "D", "E", "F" };
        System.out.println("Enter the rows and columns: ");
        int n = sc.nextInt();
        int[][] d = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println("Enter the weight From " + nodes[i] + " To " + nodes[j]);
                d[i][j] = sc.nextInt();

            }
        }
        ds.dsj(d, n, 0);
        sc.close();
    }

}