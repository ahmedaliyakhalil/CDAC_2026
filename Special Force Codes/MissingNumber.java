//Question 20 – Find the Missing Number in an Array in Java.

import java.util.Scanner;

public class MissingNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter " + size + " numbers:");

        int actualSum = 0;

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
            actualSum += arr[i];
        }

        // Numbers should range from 1 to size + 1
        int n = size + 1;

        long expectedSum = (long) n * (n + 1) / 2;

        long missing = expectedSum - actualSum;

        System.out.println("Missing number: " + missing);

        sc.close();
    }
}