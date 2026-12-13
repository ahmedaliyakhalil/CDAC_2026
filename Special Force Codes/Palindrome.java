// Question 2: Check Whether a String Is Palindrome

public class Palindrome {

    public static void main(String[] args) {
        String str = "LEVEL";

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);

        }
        if (str.equals(rev)) {
            System.out.println("Palindrome");

        } else
            System.out.println(" Not a Palindrome");

    }

}
