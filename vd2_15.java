import java.util.*;

public class vd15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Giờ (0..23): ");
        int h = sc.nextInt();
        System.out.print("Phút (0..59): ");
        int m = sc.nextInt();

        if (h < 0 || h >= 24 || m < 0 || m >= 60) {
            System.out.println("Thời gian không hợp lệ");
        } else {
            m += 1;
            if (m == 60) { m = 0; h = (h + 1) % 24; }
            System.out.printf("Sau 1 phút: %02d:%02d%n", h, m);
        }
        sc.close();
    }
}
