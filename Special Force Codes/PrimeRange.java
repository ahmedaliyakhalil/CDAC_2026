//Question 16 – Print All Prime Numbers in a Given Range.

import java.util.Scanner;

public class PrimeRange {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        if (start > end) {
            System.out.println("Invalid range.");
            sc.close();
            return;
        }

        System.out.println("Prime numbers:");

        for (int num = start; num <= end; num++) {

            boolean isPrime = num > 1;

            for (int i = 2; i < num && isPrime; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }

        sc.close();
    }
}