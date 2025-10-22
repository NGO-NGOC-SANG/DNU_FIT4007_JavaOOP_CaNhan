import java.util.*;

public class vd7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        double a = sc.nextDouble();
        System.out.print("b = ");
        double b = sc.nextDouble();
        System.out.print("c = ");
        double c = sc.nextDouble();
        System.out.println(a > 0 && b > 0 && c > 0 && Math.abs(a + b + c - 180) < 1e-9
                ? "Là 3 góc của tam giác" : "Không phải 3 góc tam giác");
        sc.close();
    }
}
