import java.util.Scanner;

public class VowelCheck {

    // Method to check vowels
    public static void checkVowels(String str) throws Exception {
        str = str.toLowerCase();

        if (!(str.contains("a") || str.contains("e") || str.contains("i") ||
              str.contains("o") || str.contains("u"))) {
            throw new Exception("Error: The string does not contain any vowels!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        try {
            checkVowels(input);
            System.out.println("The string contains at least one vowel.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
