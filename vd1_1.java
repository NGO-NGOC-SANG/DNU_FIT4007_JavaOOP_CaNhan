import java.util.*;

public class vd1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        System.out.print("Nhập b: ");
        int b = sc.nextInt();

        System.out.println("Tổng      = " + (a + b));
        System.out.println("Hiệu      = " + (a - b));
        System.out.println("Tích      = " + (a * b));
        if (b == 0) {
            System.out.println("Thương    = không xác định (b = 0)");
        } else {
            System.out.println("Thương    = " + ((double) a / b));
        }
        sc.close();
    }
}
