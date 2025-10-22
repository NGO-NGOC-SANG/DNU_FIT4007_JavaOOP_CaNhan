import java.util.*;

public class vd9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        System.out.print("Nhập b (khác 0): ");
        int b = sc.nextInt();

        String kq = (b == 0) ? "không xác định"
                             : String.valueOf((double) a / b);
        System.out.printf("%d / %d = %s%n", a, b, kq);
        sc.close();
    }
}
