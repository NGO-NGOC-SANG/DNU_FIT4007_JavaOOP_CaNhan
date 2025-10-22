import java.util.*;

public class vd3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập N: ");
        long n = sc.nextLong();
        System.out.println(n % 2 == 0 ? "N là số chẵn" : "N không phải số chẵn");
        sc.close();
    }
}
