
    public class CountVowelsExample {

    // Method to count vowels
    public static int countVowels(String str) {

        int count = 0;

        // Convert string to lowercase to handle both cases
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || 
                ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        String text = "Hello World";

        int result = countVowels(text);

        System.out.println("String: " + text);
        System.out.println("Number of vowels: " + result);
    }
}


    

