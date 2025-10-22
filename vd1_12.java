import java.util.*;

public class vd12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập a: ");
        int a = sc.nextInt();
        System.out.print("Nhập b: ");
        int b = sc.nextInt();

        a = a + b; // a = a+b
        b = a - b; // b = (a+b) - b = a (ban đầu)
        a = a - b; // a = (a+b) - a (ban đầu) = b (ban đầu)

        System.out.println("Sau hoán đổi: a = " + a + ", b = " + b);
        sc.close();
    }
}
