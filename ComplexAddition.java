import java.util.Scanner;

public class ComplexAddition{
    int real1, imag1;
    int real2, imag2;
    int realResult, imagResult;

    public ComplexAddition(int r1, int i1, int r2, int i2) {
        real1 = r1;
        imag1 = i1;
        real2 = r2;
        imag2 = i2;
    }

    public void addComplex() {
        realResult = real1 + real2;
        imagResult = imag1 + imag2;
    }

    public void displayComplex(int real, int imag,int real1, int imag1, int real2, int imag2) {
        System.out.print(real1 + " + " + imag1 + "i + ");
        System.out.print(real2 + " + " + imag2 + "i = ");
        System.out.println(real + " + " + imag + "i");
    } 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter real and imaginary parts of 1st complex number: ");
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();
        System.out.print("Enter real and imaginary parts of 2nd complex number: ");
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();

        ComplexAddition complexAdd = new ComplexAddition(r1, i1, r2, i2);

        complexAdd.addComplex();
        System.out.print("The sum of the complex numbers is: ");
        complexAdd.displayComplex(complexAdd.realResult, complexAdd.imagResult, r1, i1, r2, i2);
    }
}