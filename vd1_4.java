import java.util.*;

public class vd4 {
    static boolean laTamGiac(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập cạnh a: ");
        double a = sc.nextDouble();
        System.out.print("Nhập cạnh b: ");
        double b = sc.nextDouble();
        System.out.print("Nhập cạnh c: ");
        double c = sc.nextDouble();

        if (!laTamGiac(a, b, c)) {
            System.out.println("Ba cạnh không lập thành tam giác.");
        } else {
            double p = a + b + c;
            double s = p / 2.0;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
            System.out.printf("Chu vi  = %.6f%n", p);
            System.out.printf("Diện tích = %.6f%n", area);
        }
        sc.close();
    }
}
