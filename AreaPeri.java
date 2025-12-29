public class AreaPeri {
    public int perimeter(int l, int b) {
        return 2 * (l + b);
    }

    public int perimeter(int a, int b, int c) {
        return a + b + c;
    }

    public int perimeter(double r) {
        return 2 * (int) (3.14 * r);
    }

    public int area(int l, int b) {
        return l * b;
    }

    public int area(int a, int b, int c) {
        int s = (a + b + c) / 2;
        return (int) Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double area(double r) {
        return 3.14 * r * r;
    }
    public static void main(String[] args) {
        AreaPeri pa = new AreaPeri();
        System.out.println("Perimeter of rectangle (5, 10): " + pa.perimeter(5, 10));
        System.out.println("Perimeter of triangle (3, 4, 5): " + pa.perimeter(3, 4, 5));
        System.out.println("Perimeter of circle (7.0): " + pa.perimeter(7.0));
        System.out.println("Area of rectangle (5, 10): " + pa.area(5, 10));
        System.out.println("Area of triangle (3, 4, 5): " + pa.area(3, 4, 5));
        System.out.println("Area of circle (7.0): " + pa.area(7.0));
    }
}