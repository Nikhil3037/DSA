package TwoDimensionalArray;

import java.util.Scanner;


class Rotate90arraypwqsolution {

    public static void rotate(int[][] arr, int n) {

        // transpose
        for(int i=0;i<n;i++) {
            for(int j=0;j<=i;j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        // reverse rows
        for(int i=0;i<n;i++) {
            int a=0, b=n-1;
            while(a<b) {
                int temp = arr[i][a];
                arr[i][a] = arr[i][b];
                arr[i][b] = temp;
                a++;
                b--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();  // size

        int[][] arr = new int[n][n];

        // input
        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        rotate(arr, n);

        // output
        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}