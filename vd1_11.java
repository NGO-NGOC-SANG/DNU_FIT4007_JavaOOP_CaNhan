import java.util.*;

public class vd11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        System.out.print("Nhập b: ");
        int b = sc.nextInt();

        int c = a;
        a = b;
        b = c;

        System.out.println("Sau hoán đổi: a = " + a + ", b = " + b);
        sc.close();
    }
}
