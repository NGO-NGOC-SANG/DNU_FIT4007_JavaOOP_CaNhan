import java.util.*;

public class vd3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        double dai = sc.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        double rong = sc.nextDouble();

        double C = 2 * (dai + rong);
        double S = dai * rong;

        System.out.printf("Chu vi  = %.6f%n", C);
        System.out.printf("Diện tích = %.6f%n", S);
        sc.close();
    }
}
