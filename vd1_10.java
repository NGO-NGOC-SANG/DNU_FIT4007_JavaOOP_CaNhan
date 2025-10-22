import java.util.*;

public class vd10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập ký tự thường (a..y hoặc y): ");
        char ch = sc.next().charAt(0);

        if (ch >= 'a' && ch <= 'y') {
            System.out.println("Ký tự liền sau: " + (char) (ch + 1));
        } else if (ch == 'z') {
            System.out.println("Ký tự liền sau: (không có, đã là 'z')");
        } else {
            System.out.println("Không phải ký tự thường a..z");
        }
        sc.close();
    }
}
