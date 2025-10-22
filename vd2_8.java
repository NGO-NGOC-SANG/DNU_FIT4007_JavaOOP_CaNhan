import java.util.*;

public class vd8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a (số thực): ");
        double a = sc.nextDouble();
        boolean laNguyen = Math.abs(a - Math.rint(a)) < 1e-9;
        System.out.println(laNguyen ? "a là số nguyên" : "a không phải số nguyên");
        sc.close();
    }
}

