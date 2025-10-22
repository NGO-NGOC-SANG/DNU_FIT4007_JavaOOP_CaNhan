import java.util.*;

public class vd2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Chiều dài: ");
        double a = sc.nextDouble();
        System.out.print("Chiều rộng: ");
        double b = sc.nextDouble();
        if (a <= 0 || b <= 0) System.out.println("Kích thước không hợp lệ");
        else System.out.println(a == b ? "Là hình vuông" : "Không phải hình vuông");
        sc.close();
    }
}
