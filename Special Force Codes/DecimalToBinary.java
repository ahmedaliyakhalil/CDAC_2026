//Question 21 – Convert Decimal to Binary in Java

import java.util.Scanner;

public class DecimalToBinary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Binary: 0");
        } 
        else if (n < 0) {
            System.out.println("Please enter a non-negative number.");
        } 
        else {

            StringBuilder binary = new StringBuilder();

            while (n > 0) {

                int remainder = n % 2;

                binary.insert(0, remainder);

                n = n / 2;
            }

            System.out.println("Binary: " + binary);
        }

        sc.close();
    }
}
