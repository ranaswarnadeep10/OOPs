public class Pattern3 {
    public static void main(String[] args) {
        int rows = 3;

        for (int i = 0; i < rows; i++) {
            for (int s = 0; s < i * 2; s++) {
                System.out.print(" ");
            }
            for (int j = rows; j > i; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
