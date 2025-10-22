import java.util.*;

public class vd12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ký tự: ");
        char ch = sc.next().charAt(0);
        System.out.println((ch >= 'A' && ch <= 'Z') ? "Chữ cái in hoa" : "Không phải chữ hoa");
        sc.close();
    }
}
