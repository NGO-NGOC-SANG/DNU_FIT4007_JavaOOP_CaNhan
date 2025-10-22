import java.util.*;

public class vd1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập N: ");
        long n = sc.nextLong();
        System.out.println(n >= 0 ? "N là số tự nhiên" : "N không phải số tự nhiên");
        sc.close();
    }
}
