
    public class ReverseStringExample {

    // Method to reverse a string
    public static String reverseString(String str) {

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }

        return reversed;
    }

    public static void main(String[] args) {

        String original = "Hello";
        String result = reverseString(original);

        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + result);
    }
}


    

