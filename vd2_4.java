import java.util.*;

public class vd4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        long a = sc.nextLong();
        System.out.print("b = ");
        long b = sc.nextLong();
        if (a == b) System.out.println("a = b");
        else System.out.println("Số lớn hơn: " + (a > b ? a : b));
        sc.close();
    }
}
