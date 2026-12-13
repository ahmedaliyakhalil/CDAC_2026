
//1. Reverse a String

public class ReverseAString {
    public static void main(String[] args) {
        String str = "HELLO";

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);

        }
        System.out.println(rev);

    }

}
