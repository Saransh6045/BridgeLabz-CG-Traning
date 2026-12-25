package Day_5;
import java.util.Scanner;

public class SaddlePoint {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 3;
        int[][] arr = new int[n][n];

        // Taking matrix input
        System.out.println("Enter 9 elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        // Check minimum element of each row
        for (int i = 0; i < n; i++) {

            int minCol = 0;

            for (int j = 1; j < n; j++) {
                if (arr[i][j] < arr[i][minCol]) {
                    minCol = j;
                }
            }

            // Check whether it is maximum in its column
            boolean isMax = true;

            for (int k = 0; k < n; k++) {
                if (arr[k][minCol] > arr[i][minCol]) {
                    isMax = false;
                    break;
                }
            }

            if (isMax) {
                System.out.println("Saddle Point: " + arr[i][minCol]
                        + " at (Row " + (i + 1)
                        + ", Col " + (minCol + 1) + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found.");
        }

        sc.close();
    }
}

