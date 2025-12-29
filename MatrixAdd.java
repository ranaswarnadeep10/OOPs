import java.util.Scanner;

public class MatrixAdd {
    int[][] matrix1;
    int[][] matrix2;
    int[][] result;
    int rows, cols;

    public MatrixAdd(int r, int c) {
        rows = r;
        cols = c;
        matrix1 = new int[rows][cols];
        matrix2 = new int[rows][cols];
        result = new int[rows][cols];
    }

    public void addMatrices() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
    }

    public void displayMatrix(int[][] matrix) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    } 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();

        MatrixAdd matrixAdd = new MatrixAdd(r, c);

        System.out.println("Enter elements of 1st matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrixAdd.matrix1[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of 2nd matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrixAdd.matrix2[i][j] = sc.nextInt();
            }
        }

        matrixAdd.addMatrices();

        System.out.println("Resultant Matrix:");
        matrixAdd.displayMatrix(matrixAdd.result);
    }
}