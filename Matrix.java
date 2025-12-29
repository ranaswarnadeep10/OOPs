import java.util.Scanner;

public class Matrix {
    int[][] matrix1;
    int r1,c1;

    public Matrix(int r, int c){
        r1 = r;
        c1 = c;
        matrix1 = new int[r1][c1];
    }

    public void inputMatrix(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter elements of the matrix:");
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                matrix1[i][j] = sc.nextInt();
            }
        }
    }  

    public void display(int[][] matrix){
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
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

        Matrix matrix = new Matrix(r, c);


        matrix.inputMatrix();
        System.out.println("The matrix is:");
        matrix.display(matrix.matrix1);
    }
}