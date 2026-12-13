//Question 19 – Pascal's Triangle in Java

import java.util.Scanner;

public class PascalsTriangle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            // Print spaces for alignment
            for (int space = 0; space < n - i - 1; space++) {
                System.out.print(" ");
            }

            int num = 1;

            // Print numbers in each row
            for (int j = 0; j <= i; j++) {

                System.out.print(num + " ");

                num = num * (i - j) / (j + 1);
            }

            System.out.println();
        }

        sc.close();
    }
}