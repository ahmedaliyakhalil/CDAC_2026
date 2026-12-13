// Question 11 – Check Whether a Number Is an Armstrong Number.

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Negative numbers are not Armstrong numbers.");
            sc.close();
            return;
        }

        int original = n;
        int temp = n;

        // Count number of digits
        int digits = 0;

        if (temp == 0) {
            digits = 1;
        } else {
            while (temp > 0) {
                digits++;
                temp = temp / 10;
            }
        }

        // Calculate Armstrong sum
        temp = original;
        int sum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            int power = 1;

            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }

            sum = sum + power;

            temp = temp / 10;
        }

        if (sum == original) {
            System.out.println(original + " is an Armstrong Number");
        } else {
            System.out.println(original + " is Not an Armstrong Number");
        }

        sc.close();
    }
}