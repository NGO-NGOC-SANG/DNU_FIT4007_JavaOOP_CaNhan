import java.util.*;

public class vd9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập N (nguyên dương): ");
        long n = sc.nextLong();
        if (n <= 0) {
            System.out.println("N không phải số chính phương");
        } else {
            long r = Math.round(Math.sqrt(n));
            System.out.println(r * r == n ? "N là số chính phương" : "N không phải số chính phương");
        }
        sc.close();
    }
}
