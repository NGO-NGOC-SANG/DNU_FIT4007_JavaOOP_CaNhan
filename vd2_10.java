import java.util.*;

public class vd10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        long a = sc.nextLong();
        System.out.print("b = ");
        long b = sc.nextLong();
        System.out.print("c = ");
        long c = sc.nextLong();
        boolean ok = (a > 0 && b > 0 && c > 0) && (a % b == 0) && (b % c == 0);
        System.out.println(ok ? "Đúng: b là ước của a và bội của c" : "Sai");
        sc.close();
    }
}
