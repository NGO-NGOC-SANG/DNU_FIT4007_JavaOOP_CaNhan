import java.util.*;

public class vd7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên N (|N| >= 10): ");
        int n = sc.nextInt();
        int penultimate = (Math.abs(n) / 10) % 10;
        System.out.println("Chữ số gần cuối = " + penultimate);
        sc.close();
    }
}
