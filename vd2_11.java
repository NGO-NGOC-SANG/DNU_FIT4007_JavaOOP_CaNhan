import java.util.*;

public class vd11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ký tự: ");
        char ch = sc.next().charAt(0);
        System.out.println((ch >= 'a' && ch <= 'z') ? "Chữ cái in thường" : "Không phải chữ thường");
        sc.close();
    }
}
