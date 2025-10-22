import java.util.*;

public class vd6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nguyên N: ");
        int n = sc.nextInt();
        int last = Math.abs(n) % 10;
        System.out.println("Chữ số cuối cùng = " + last);
        sc.close();
    }
}
