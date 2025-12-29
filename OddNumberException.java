import java.util.Scanner;
public class OddNumberException {

    // Method that checks if a number is odd
    public static void checkEven(int number) throws Exception {
        if (number % 2 != 0) {
            throw new Exception("Exception: The number " + number + " is odd!");
        } else {
            System.out.println("The number " + number + " is even. No exception thrown.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        try {
            checkEven(num);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
        
    }
}