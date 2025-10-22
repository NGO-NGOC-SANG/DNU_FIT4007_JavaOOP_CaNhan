import java.util.*;

public class vd2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập bán kính r: ");
        double r = sc.nextDouble();

        double C = 2 * Math.PI * r;
        double S = Math.PI * r * r;

        System.out.printf("Chu vi  = %.6f%n", C);
        System.out.printf("Diện tích = %.6f%n", S);
        sc.close();
    }
}
