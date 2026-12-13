// Question 13 – Find GCD (Greatest Common Divisor) of Two Numbers.

import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        // Handle negative numbers
        a = Math.abs(a);
        b = Math.abs(b);

        int originalA = a;
        int originalB = b;

        while (b != 0) {

            int remainder = a % b;

            a = b;
            b = remainder;
        }

        System.out.println("GCD of " + originalA + " and "
                + originalB + " = " + a);

        sc.close();
    }
}